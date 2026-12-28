package com.rushi.jarvis;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.speech.RecognizerIntent;
import android.speech.tts.TextToSpeech;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

public class MainActivity extends Activity {
    private TextToSpeech tts;
    private TextView text;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setGravity(Gravity.CENTER);
        text = new TextView(this);
        text.setText("JARVIS");
        text.setTextSize(30);
        text.setGravity(Gravity.CENTER);
        Button mic = new Button(this);
        mic.setText("BOLO");
        mic.setOnClickListener(v -> {
            Intent i = new Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH);
            i.putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM);
            i.putExtra(RecognizerIntent.EXTRA_LANGUAGE, "hi-IN");
            try {
                startActivityForResult(i, 1);
            } catch (Exception e) {
                text.setText("Google speech app nahi mila");
            }
        });
        box.addView(text);
        box.addView(mic);
        setContentView(box);
        tts = new TextToSpeech(this, s -> {
            if (s == TextToSpeech.SUCCESS) tts.setLanguage(new Locale("hi", "IN"));
        });
    }

    @Override
    protected void onActivityResult(int code, int result, Intent data) {
        if (code != 1 || result != RESULT_OK || data == null) return;
        ArrayList<String> words = data.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS);
        if (words == null || words.isEmpty()) return;
        String said = words.get(0);
        String reply = "Aapne kaha: " + said;
        if (said.toLowerCase().contains("time") || said.contains("टाइम") || said.contains("बजे")) {
            reply = "Abhi time hai " + new SimpleDateFormat("h:mm a", Locale.US).format(new Date());
        }
        text.setText(reply);
        tts.speak(reply, TextToSpeech.QUEUE_FLUSH, null, "r");
    }

    @Override
    protected void onDestroy() {
        tts.shutdown();
        super.onDestroy();
    }
}
