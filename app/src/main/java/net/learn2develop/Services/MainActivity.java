package net.learn2develop.Services;

import android.app.Activity;
import android.os.AsyncTask;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;

public class MainActivity extends Activity {

	private EditText etPrompt;
	private TextView tvResponse;
	private Button btnSend;

	// Paste your Groq API key here
	private static final String API_KEY = "PASTE_GROQ_API_KEY_HERE";

	// Groq OpenAI-compatible chat completions endpoint
	private static final String ENDPOINT = "https://api.groq.com/openai/v1/chat/completions";

	// Choose a Groq-supported chat model
	private static final String MODEL = "llama-3.3-70b-versatile";

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_main);

		etPrompt = findViewById(R.id.etPrompt);
		tvResponse = findViewById(R.id.tvResponse);
		btnSend = findViewById(R.id.btnSend);

		btnSend.setOnClickListener(v -> {
			String prompt = etPrompt.getText().toString().trim();
			setTitle("Android LLM App");
			if (prompt.isEmpty()) {
				tvResponse.setText("Please enter a prompt.");
				return;
			}

			tvResponse.setText("Loading...");
			new LLMTask().execute(prompt);
		});
	}

	private class LLMTask extends AsyncTask<String, Void, String> {

		@Override
		protected String doInBackground(String... strings) {
			String prompt = strings[0];
			HttpURLConnection connection = null;

			try {
				URL url = new URL(ENDPOINT);
				connection = (HttpURLConnection) url.openConnection();
				connection.setRequestMethod("POST");
				connection.setRequestProperty("Authorization", "Bearer " + API_KEY);
				connection.setRequestProperty("Content-Type", "application/json");
				connection.setDoOutput(true);
				connection.setDoInput(true);

				// Build request JSON
				JSONObject userMessage = new JSONObject();
				userMessage.put("role", "user");
				userMessage.put("content", prompt);

				JSONArray messages = new JSONArray();
				messages.put(userMessage);

				JSONObject requestBody = new JSONObject();
				requestBody.put("model", MODEL);
				requestBody.put("messages", messages);

				OutputStream os = connection.getOutputStream();
				BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(os, "UTF-8"));
				writer.write(requestBody.toString());
				writer.flush();
				writer.close();
				os.close();

				int responseCode = connection.getResponseCode();

				BufferedReader reader;
				if (responseCode >= 200 && responseCode < 300) {
					reader = new BufferedReader(
							new InputStreamReader(connection.getInputStream())
					);
				} else {
					reader = new BufferedReader(
							new InputStreamReader(connection.getErrorStream())
					);
				}

				StringBuilder responseBuilder = new StringBuilder();
				String line;
				while ((line = reader.readLine()) != null) {
					responseBuilder.append(line);
				}
				reader.close();

				String response = responseBuilder.toString();

				if (responseCode < 200 || responseCode >= 300) {
					return "API Error:\n" + response;
				}

				// Parse: choices[0].message.content
				JSONObject jsonResponse = new JSONObject(response);
				JSONArray choices = jsonResponse.getJSONArray("choices");
				JSONObject firstChoice = choices.getJSONObject(0);
				JSONObject message = firstChoice.getJSONObject("message");
				return message.getString("content");

			} catch (Exception e) {
				return "Error: " + e.getMessage();
			} finally {
				if (connection != null) {
					connection.disconnect();
				}
			}
		}

		@Override
		protected void onPostExecute(String result) {
			result = result.replace("**", "");   // remove markdown
			tvResponse.setText(result.replace("\n", "\n\n"));
		}
	}
}