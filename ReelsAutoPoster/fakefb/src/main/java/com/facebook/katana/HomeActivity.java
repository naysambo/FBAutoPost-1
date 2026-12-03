package com.facebook.katana;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;

/** Fake home feed: "What's on your mind?" and a Menu tab (labelled "Menu, tab 6 of 6" like Facebook). */
public class HomeActivity extends Activity {
    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        LinearLayout col = FakeFb.column(this);
        LinearLayout tabs = new LinearLayout(this);
        tabs.addView(FakeFb.label(this, "facebook", 22));
        TextView menu = FakeFb.label(this, "☰", 22);
        menu.setContentDescription("Menu, tab 6 of 6");
        menu.setClickable(true);
        menu.setOnClickListener(v -> startActivity(new Intent(this, MenuActivity.class)));
        tabs.addView(menu);
        col.addView(tabs);
        TextView box = FakeFb.label(this, "What's on your mind?", 18);
        box.setClickable(true);
        box.setOnClickListener(v -> startActivity(new Intent(this, ComposerActivity.class)));
        col.addView(box);
        col.addView(FakeFb.label(this, "Someone shared a photo", 14));
        setContentView(col);
    }
}
