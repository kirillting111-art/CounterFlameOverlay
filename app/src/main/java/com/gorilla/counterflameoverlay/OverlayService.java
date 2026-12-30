package com.gorilla.counterflameoverlay;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.graphics.PixelFormat;
import android.os.Build;
import android.os.IBinder;
import android.view.Gravity;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class OverlayService extends Service {
    private static final String CHANNEL = "overlay_demo";
    private WindowManager windowManager;
    private LinearLayout panel;

    private int dp(float value) {
        return (int) (value * getResources().getDisplayMetrics().density + 0.5f);
    }

    @Override
    public void onCreate() {
        super.onCreate();
        createNotificationChannel();
        Notification notification = new Notification.Builder(this, CHANNEL)
                .setContentTitle("Counter Flame demo panel")
                .setContentText("Floating debug panel is active")
                .setSmallIcon(android.R.drawable.ic_menu_view)
                .build();
        startForeground(7, notification);
        showPanel();
    }

    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel channel = new NotificationChannel(
                    CHANNEL, "Overlay demo", NotificationManager.IMPORTANCE_LOW);
            getSystemService(NotificationManager.class).createNotificationChannel(channel);
        }
    }

    private void showPanel() {
        if (!android.provider.Settings.canDrawOverlays(this) || panel != null) return;
        windowManager = (WindowManager) getSystemService(WINDOW_SERVICE);
        panel = new LinearLayout(this);
        panel.setOrientation(LinearLayout.VERTICAL);
        panel.setPadding(dp(12), dp(10), dp(12), dp(10));
        panel.setBackgroundColor(0xEE17212B);

        TextView heading = new TextView(this);
        heading.setText("GORILLA • DEBUG");
        heading.setTextColor(0xFFFFFFFF);
        heading.setTextSize(16);
        panel.addView(heading);

        addDemoSwitch("Player labels • demo");
        addDemoSwitch("Distance • demo");
        addDemoSwitch("FOV indicator • demo");

        Button close = new Button(this);
        close.setText("HIDE");
        close.setOnClickListener(v -> stopSelf());
        panel.addView(close);

        int type = Build.VERSION.SDK_INT >= Build.VERSION_CODES.O
                ? WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
                : WindowManager.LayoutParams.TYPE_PHONE;
        WindowManager.LayoutParams params = new WindowManager.LayoutParams(
                dp(230), WindowManager.LayoutParams.WRAP_CONTENT, type,
                WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE
                        | WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,
                PixelFormat.TRANSLUCENT);
        params.gravity = Gravity.TOP | Gravity.START;
        params.x = dp(18);
        params.y = dp(100);
        windowManager.addView(panel, params);
    }

    private void addDemoSwitch(String label) {
        Button toggle = new Button(this);
        toggle.setText("OFF  |  " + label);
        toggle.setTextSize(11);
        toggle.setOnClickListener(v -> {
            boolean enabled = toggle.getText().toString().startsWith("OFF");
            toggle.setText((enabled ? "ON   |  " : "OFF  |  ") + label);
        });
        panel.addView(toggle);
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        return START_NOT_STICKY;
    }

    @Override
    public void onDestroy() {
        if (windowManager != null && panel != null) {
            windowManager.removeView(panel);
            panel = null;
        }
        stopForeground(true);
        super.onDestroy();
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}
