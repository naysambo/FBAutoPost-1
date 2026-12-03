package com.facebook.katana;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

/** Fake Menu: a long list; "Professional dashboard" is far down, so it must be scrolled to. */
public class MenuActivity extends Activity {
    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        ScrollView sv = new ScrollView(this);
        LinearLayout col = FakeFb.column(this);
        col.addView(FakeFb.label(this, "Menu", 24));
        String[] items = {"Friends", "Memories", "Saved", "Groups", "Video", "Marketplace", "Feeds", "Events",
                "Gaming", "Pages", "Ads Manager", "Fundraisers", "Messenger Kids", "Weather", "Birthdays",
                "Recent ad activity", "Orders and payments", "Avatars", "Games", "Climate Science Center"};
        for (String it : items) {
            TextView t = FakeFb.label(this, it, 18);
            t.setPadding(24, 40, 24, 40);
            col.addView(t);
        }
        TextView dash = FakeFb.label(this, "Professional dashboard", 18);
        dash.setPadding(24, 40, 24, 40);
        dash.setClickable(true);
        dash.setOnClickListener(v -> startActivity(new Intent(this, DashboardActivity.class)));
        col.addView(dash);
        col.addView(FakeFb.label(this, "Settings & privacy", 18));
        sv.addView(col);
        setContentView(sv);
    }
}
