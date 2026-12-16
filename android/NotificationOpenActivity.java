package com.abdualrhmanalmosheqh.blogapp;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import org.beeware.android.MainActivity;

/** Forward a system notification to the app's own reader. */
public class NotificationOpenActivity extends Activity {
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        if (state == null) {
            String id = getIntent().getStringExtra("article_id");
            if (NotificationHistory.queueOpen(this, id)) {
                Intent launch = new Intent(this, MainActivity.class);
                launch.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(launch);
            } else {
                Toast.makeText(this, "تعذر فتح الإشعار. يمكنك العثور على المقال في التطبيق.",
                    Toast.LENGTH_LONG).show();
            }
        }
        finish();
    }
}
