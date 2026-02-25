package co.edu.unipiloto.mymessenger;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class CreateMessageActivity extends AppCompatActivity {

    public static ArrayList<String> chatHistory = new ArrayList<>();
    private LinearLayout messagesContainer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_message);

        messagesContainer = findViewById(R.id.messagesContainer);
        EditText editText = findViewById(R.id.editTextMessage);
        Button button = findViewById(R.id.buttonSend);

        button.setOnClickListener(v -> {

            String message = editText.getText().toString();

            if(!message.isEmpty()) {

                chatHistory.add("CLIENTE: " + message);
                editText.setText("");

                Intent intent = new Intent(this, ReceiveMessageActivity.class);
                startActivity(intent);
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        showMessages();
    }

    private void showMessages(){
        messagesContainer.removeAllViews();

        for(String message : chatHistory){
            TextView tv = new TextView(this);
            tv.setText(message);
            messagesContainer.addView(tv);
        }
    }
}