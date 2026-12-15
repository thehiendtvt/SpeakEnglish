package com.noi.app;

import android.app.*;
import android.content.*;

public class Reminder extends BroadcastReceiver {
    @Override public void onReceive(Context c, Intent i) {
        NotificationManager n = c.getSystemService(NotificationManager.class);
        n.createNotificationChannel(new NotificationChannel("r", "Nhắc học", NotificationManager.IMPORTANCE_DEFAULT));
        PendingIntent open = PendingIntent.getActivity(c, 0, new Intent(c, MainActivity.class), PendingIntent.FLAG_IMMUTABLE);
        n.notify(1, new Notification.Builder(c, "r")
            .setSmallIcon(android.R.drawable.ic_popup_reminder)
            .setContentTitle("Đến giờ học tiếng Anh")
            .setContentText("Vài phút thôi để giữ chuỗi ngày học.")
            .setContentIntent(open).setAutoCancel(true).build());
    }
}
