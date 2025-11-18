package com.app.videoeditor.WaSaver;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager.widget.ViewPager;

import com.app.videoeditor.R;
import com.google.android.material.tabs.TabLayout;

public class WABusiActivity extends AppCompatActivity implements View.OnClickListener {

    private WAPagerAdapter adapter;
    private ViewPager viewPager;
    private TabLayout tabLayout;

    private int[] imageUnPress = {R.drawable.tab_btn_press, R.drawable.tab_btn_press};
    private int[] imagePress = {R.drawable.tab_btn_unpress, R.drawable.tab_btn_unpress};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_wawhats);

        viewPager = findViewById(R.id.viewpager);
        viewPager.setOffscreenPageLimit(2);
        adapter = new WAPagerAdapter(getSupportFragmentManager());
        viewPager.setAdapter(adapter);
        tabLayout = findViewById(R.id.sliding_tabs);

        tabLayout.setupWithViewPager(viewPager);

        for (int i = 0; i < tabLayout.getTabCount(); i++) {
            TabLayout.Tab tab = tabLayout.getTabAt(i);
            tab.setCustomView(getTabView(i));
        }

        View v = LayoutInflater.from(this).inflate(R.layout.custom_tab, null);
        TextView img = v.findViewById(R.id.imgView);
        img.setBackgroundResource(imageUnPress[0]);
        LinearLayout.LayoutParams param = LayManager.setLinParams(this, 400, 110);
        img.setText(R.string.recent_status);
        img.setTextColor(getResources().getColor(R.color.tab_press_text_color));
        img.setLayoutParams(param);

        TabLayout.Tab firstTab = tabLayout.getTabAt(0);
        firstTab.setCustomView(null);
        firstTab.setCustomView(v);

        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                viewPager.setCurrentItem(tab.getPosition());
                tab.setCustomView(null);
                tab.setCustomView(getTabViewUn(tab.getPosition()));
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {
                tab.setCustomView(null);
                tab.setCustomView(getTabView(tab.getPosition()));
            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) {}
        });

        viewPager.setCurrentItem(0);

        //waBusiBtn.setOnClickListener(this);
    }

    public View getTabView(int position) {
        View v = LayoutInflater.from(this).inflate(R.layout.custom_tab, null);
        TextView img = v.findViewById(R.id.imgView);
        img.setBackgroundResource(imagePress[position]);

        LinearLayout.LayoutParams param = LayManager.setLinParams(this, 400, 110);
        img.setLayoutParams(param);

        if (position == 0) {
            img.setText(R.string.recent_status);
            img.setTextColor(getResources().getColor(R.color.tab_unpress_text_color));
        } else {
            img.setText(R.string.help);
            img.setTextColor(getResources().getColor(R.color.tab_unpress_text_color));
        }

        return v;
    }

    public View getTabViewUn(int position) {
        View v = LayoutInflater.from(this).inflate(R.layout.custom_tab, null);
        TextView img = v.findViewById(R.id.imgView);
        img.setBackgroundResource(imageUnPress[position]);

        LinearLayout.LayoutParams param = LayManager.setLinParams(this, 400, 110);
        img.setLayoutParams(param);

        if (position == 0) {
            img.setText(R.string.recent_status);
            img.setTextColor(getResources().getColor(R.color.tab_press_text_color));
        } else {
            img.setText(R.string.help);
            img.setTextColor(getResources().getColor(R.color.tab_press_text_color));
        }

        return v;
    }

    @Override
    public void onClick(View v) {

    }
}
