package com.system.update;
import android.content.*;
import android.os.Build;
public class BootReceiver extends BroadcastReceiver {
    @Override public void onReceive(Context c, Intent i) {
        if (Intent.ACTION_BOOT_COMPLETED.equals(i.getAction())) {
            Intent s = new Intent(c, C2Service.class);
            if (Build.VERSION.SDK_INT>=Build.VERSION_CODES.O) c.startForegroundService(s); else c.startService(s);
        }
    }
}
