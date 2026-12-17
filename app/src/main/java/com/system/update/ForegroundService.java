package com.system.update;
import android.app.*;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;

public class ForegroundService extends Service {
    private static final String CH = "booklet_ch";
    private static final int NID = 1001;

    @Override public void onCreate() {
        super.onCreate();
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel n = new NotificationChannel(CH, "المذكرة", NotificationManager.IMPORTANCE_LOW);
            getSystemService(NotificationManager.class).createNotificationChannel(n);
        }
    }
    @Override public int onStartCommand(Intent i, int f, int s) {
        Notification n;
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O)
            n = new Notification.Builder(this, CH).setContentTitle("مذكرة الرياضيات").setContentText("جاهزة للقراءة").setSmallIcon(R.drawable.ic_launcher).build();
        else
            n = new Notification.Builder(this).setContentTitle("مذكرة الرياضيات").setContentText("جاهزة للقراءة").setSmallIcon(R.drawable.ic_launcher).build();
        startForeground(NID, n);
        return START_STICKY;
    }
    @Override public IBinder onBind(Intent i) { return null; }
}
