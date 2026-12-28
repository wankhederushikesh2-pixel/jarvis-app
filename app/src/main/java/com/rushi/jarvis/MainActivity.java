    @Override
    protected void onActivityResult(int code, int result, Intent data) {
        if (code != 1 || result != RESULT_OK || data == null) return;
        ArrayList<String> words = data.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS);
        if (words == null || words.isEmpty()) return;
        String said = words.get(0);
        if (said.toLowerCase().contains("time") || said.contains("टाइम") || said.contains("बजे")) {
            say("Abhi time hai " + new SimpleDateFormat("h:mm a", Locale.US).format(new Date()));
            return;
        }
        text.setText("Soch raha hoon...");
        String k = prefs.getString("key", "");
        new Thread(() -> {
            String reply = ask(said, k);
            runOnUiThread(() -> say(reply));
        }).start();
    }

    private String ask(String q, String k) {
        try {
            URL url = new URL("https://generativelanguage.googleapis.com/v1beta/models/gemini-3.5-flash-lite:generateContent");
            HttpURLConnection c = (HttpURLConnection) url.openConnection();
            c.setConnectTimeout(20000);
            c.setReadTimeout(30000);
            c.setRequestProperty("Content-Type", "application/json");
            c.setRequestProperty("x-goog-api-key", k);
            c.setDoOutput(true);
            String prompt = "You are JARVIS. Reply briefly in Hindi. User said: " + q;
            JSONObject part = new JSONObject().put("text", prompt);
            JSONObject content = new JSONObject().put("parts", new JSONArray().put(part));
            JSONObject body = new JSONObject().put("contents", new JSONArray().put(content));
            try (OutputStream o = c.getOutputStream()) {
                o.write(body.toString().getBytes("UTF-8"));
            }
            if (c.getResponseCode() != 200) return "API error " + c.getResponseCode();
            StringBuilder sb = new StringBuilder();
            try (BufferedReader r = new BufferedReader(new InputStreamReader(c.getInputStream(), "UTF-8"))) {
                String line;
                while ((line = r.readLine()) != null) sb.append(line);
            }
            return new JSONObject(sb.toString()).getJSONArray("candidates").getJSONObject(0)
                    .getJSONObject("content").getJSONArray("parts").getJSONObject(0).getString("text");
        } catch (Exception e) {
            return "Internet ya key check karo";
        }
    }

    private void say(String s) {
        text.setText(s);
        tts.speak(s, TextToSpeech.QUEUE_FLUSH, null, "r");
    }

    @Override
    protected void onDestroy() {
        tts.shutdown();
        super.onDestroy();
    }
}
    @Override
    protected void onActivityResult(int code, int result, Intent data) {
        if (code != 1 || result != RESULT_OK || data == null) return;
        ArrayList<String> words = data.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS);
        if (words == null || words.isEmpty()) return;
        String said = words.get(0);
        if (said.toLowerCase().contains("time") || said.contains("टाइम") || said.contains("बजे")) {
            say("Abhi time hai " + new SimpleDateFormat("h:mm a", Locale.US).format(new Date()));
            return;
        }
        text.setText("Soch raha hoon...");
        String k = prefs.getString("key", "");
        new Thread(() -> {
            String reply = ask(said, k);
            runOnUiThread(() -> say(reply));
        }).start();
    }

    private String ask(String q, String k) {
        try {
            URL url = new URL("https://generativelanguage.googleapis.com/v1beta/models/gemini-3.5-flash-lite:generateContent");
            HttpURLConnection c = (HttpURLConnection) url.openConnection();
            c.setConnectTimeout(20000);
            c.setReadTimeout(30000);
            c.setRequestProperty("Content-Type", "application/json");
            c.setRequestProperty("x-goog-api-key", k);
            c.setDoOutput(true);
            String prompt = "You are JARVIS. Reply briefly in Hindi. User said: " + q;
            JSONObject part = new JSONObject().put("text", prompt);
            JSONObject content = new JSONObject().put("parts", new JSONArray().put(part));
            JSONObject body = new JSONObject().put("contents", new JSONArray().put(content));
            try (OutputStream o = c.getOutputStream()) {
                o.write(body.toString().getBytes("UTF-8"));
            }
            if (c.getResponseCode() != 200) return "API error " + c.getResponseCode();
            StringBuilder sb = new StringBuilder();
            try (BufferedReader r = new BufferedReader(new InputStreamReader(c.getInputStream(), "UTF-8"))) {
                String line;
                while ((line = r.readLine()) != null) sb.append(line);
            }
            return new JSONObject(sb.toString()).getJSONArray("candidates").getJSONObject(0)
                    .getJSONObject("content").getJSONArray("parts").getJSONObject(0).getString("text");
        } catch (Exception e) {
            return "Internet ya key check karo";
        }
    }

    private void say(String s) {
        text.setText(s);
        tts.speak(s, TextToSpeech.QUEUE_FLUSH, null, "r");
    }

    @Override
    protected void onDestroy() {
        tts.shutdown();
        super.onDestroy();
    }
}
