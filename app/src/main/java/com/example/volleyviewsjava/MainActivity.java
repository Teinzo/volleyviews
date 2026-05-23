package com.example.volleyviewsjava;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import org.json.JSONException;
import org.json.JSONObject;

public class MainActivity extends AppCompatActivity {
    private TextView textView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        textView = findViewById(R.id.textview);  // ← Empty Views Activity TextView ID!

        String url = "https://jsonplaceholder.typicode.com/posts/1";

        JsonObjectRequest request = new JsonObjectRequest(Request.Method.GET, url, null,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        try {
                            String title = response.getString("title");
                            String body = response.getString("body");
                            textView.setText("TITLE:\n" + title + "\n\nBODY:\n" + body);
                            Toast.makeText(MainActivity.this, "✅ UČITANO!", Toast.LENGTH_SHORT).show();
                        } catch (JSONException e) {
                            Toast.makeText(MainActivity.this, "JSON ERROR", Toast.LENGTH_SHORT).show();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(MainActivity.this, "❌ " + error.getMessage(), Toast.LENGTH_LONG).show();
                        textView.setText("NETWORK ERROR");
                    }
                });

        VolleySingleton.getInstance(this).addToRequestQueue(request);
    }
}
