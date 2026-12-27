package com.unborn.monkelive;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.media.projection.MediaProjectionManager;
import android.os.Build;
import android.os.Bundle;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    private static final int REQUEST_SCREEN_CAPTURE = 4101;
    private MediaProjectionManager projectionManager;
    private TextView status;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        projectionManager = (MediaProjectionManager) getSystemService(Context.MEDIA_PROJECTION_SERVICE);
        buildScreen();
    }

    private void buildScreen() {
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER_HORIZONTAL);
        root.setPadding(28, 36, 28, 28);
        root.setBackgroundColor(0xFF101216);

        TextView title = new TextView(this);
        title.setText("MONKE LIVE");
        title.setTextColor(0xFFFFD54A);
        title.setTextSize(30);
        title.setGravity(Gravity.CENTER);
        title.setPadding(0, 12, 0, 18);
        root.addView(title, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        TextView description = new TextView(this);
        description.setText("Quest screen recorder\n\nStart capture to show Android's screen-sharing permission prompt. Recording begins only after you approve it.");
        description.setTextColor(0xFFE4E7EB);
        description.setTextSize(16);
        description.setGravity(Gravity.CENTER);
        description.setPadding(8, 8, 8, 24);
        root.addView(description, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        Button start = new Button(this);
        start.setText("START SCREEN RECORDING");
        start.setOnClickListener(v -> {
            if (projectionManager != null) {
                startActivityForResult(
                        projectionManager.createScreenCaptureIntent(),
                        REQUEST_SCREEN_CAPTURE
                );
            } else {
                status.setText("Screen capture is not available on this device.");
            }
        });
        root.addView(start, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        Button stop = new Button(this);
        stop.setText("STOP RECORDING");
        stop.setOnClickListener(v -> {
            Intent stopIntent = new Intent(this, ScreenCaptureService.class);
            stopIntent.setAction(ScreenCaptureService.ACTION_STOP);
            startService(stopIntent);
            status.setText("Stop requested. Your recording is saved in this app's Movies folder.");
        });
        LinearLayout.LayoutParams stopParams = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        stopParams.topMargin = 12;
        root.addView(stop, stopParams);

        status = new TextView(this);
        status.setText("Status: idle");
        status.setTextColor(0xFFFFD54A);
        status.setTextSize(15);
        status.setGravity(Gravity.CENTER);
        status.setPadding(8, 24, 8, 20);
        root.addView(status, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        TextView privacy = new TextView(this);
        privacy.setText("PRIVACY & DEVICE NOTES\n• Recording is visible and requires your approval each time.\n• This starter build records screen video only — no microphone or game audio.\n• Quest OS or protected apps may block capture.\n• No Meta login, TikTok streaming, AI moderation, or username recognition is connected yet.\n• Record only when everyone shown or heard has agreed.");
        privacy.setTextColor(0xFFB8C0CC);
        privacy.setTextSize(13);
        privacy.setPadding(12, 18, 12, 12);
        root.addView(privacy, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        setContentView(root);
    }

    @Override
    @SuppressWarnings("deprecation")
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == REQUEST_SCREEN_CAPTURE) {
            if (resultCode == RESULT_OK && data != null) {
                Intent serviceIntent = new Intent(this, ScreenCaptureService.class);
                serviceIntent.putExtra(ScreenCaptureService.EXTRA_RESULT_CODE, resultCode);
                serviceIntent.putExtra(ScreenCaptureService.EXTRA_RESULT_DATA, data);
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                    startForegroundService(serviceIntent);
                } else {
                    startService(serviceIntent);
                }
                status.setText("Status: starting screen recording");
            } else {
                status.setText("Status: screen recording permission was not granted");
            }
        }
    }
}
