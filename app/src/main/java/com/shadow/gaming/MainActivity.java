package com.shadow.gaming;

import android.app.;
import android.os.;
import android.graphics.Color;
import android.view.;
import android.widget.;

public class MainActivity extends Activity {
@Override
protected void onCreate(Bundle b) {
super.onCreate(b);

    LinearLayout layout = new LinearLayout(this);
    layout.setOrientation(1);
    layout.setGravity(Gravity.CENTER);
    layout.setPadding(25,25,25,25);
    layout.setBackgroundColor(Color.rgb(5,10,25));

    TextView title = new TextView(this);
    title.setText("SHADOW GAMING AI");
    title.setTextColor(Color.CYAN);
    title.setTextSize(28);
    title.setGravity(Gravity.CENTER);

    TextView avatar = new TextView(this);
    avatar.setText("◉");
    avatar.setTextColor(Color.CYAN);
    avatar.setTextSize(110);
    avatar.setGravity(Gravity.CENTER);

    TextView status = new TextView(this);
    status.setText("YOUR GAMING COMPANION");
    status.setTextColor(Color.WHITE);
    status.setTextSize(16);
    status.setGravity(Gravity.CENTER);

    Button sensitivity = new Button(this);
    sensitivity.setText("DEVICE SENSITIVITY GUIDE");

    Button talk = new Button(this);
    talk.setText("TALK TO SHADOW");

    Button screen = new Button(this);
    screen.setText("SCREEN ANALYSIS");

    layout.addView(title);
    layout.addView(avatar);
    layout.addView(status);
    layout.addView(sensitivity);
    layout.addView(talk);
    layout.addView(screen);

    setContentView(layout);

    sensitivity.setOnClickListener(v ->
        Toast.makeText(this,"Device sensitivity guide coming soon!",Toast.LENGTH_SHORT).show());

    talk.setOnClickListener(v ->
        Toast.makeText(this,"Voice assistant coming soon!",Toast.LENGTH_SHORT).show());

    screen.setOnClickListener(v ->
        Toast.makeText(this,"Screen analysis setup coming soon!",Toast.LENGTH_SHORT).show());
}

}
