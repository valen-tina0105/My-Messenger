package co.edu.unipiloto.mymessenger;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ReceiveMessageActivity extends AppCompatActivity {

    private LinearLayout messagesContainer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_receive_message);

        messagesContainer = findViewById(R.id.messagesContainer);
        EditText editText = findViewById(R.id.editTextResponse);
        Button replyButton = findViewById(R.id.buttonReply);

        // Responder al cliente
        replyButton.setOnClickListener(v -> {

            String message = editText.getText().toString();

            if(!message.isEmpty()){
                CreateMessageActivity.chatHistory.add("ESTACIÓN: " + message);
                editText.setText("");

                Intent intent = new Intent(this, CreateMessageActivity.class);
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

        for(String message : CreateMessageActivity.chatHistory){
            TextView tv = new TextView(this);
            tv.setText(message);
            messagesContainer.addView(tv);
        }
    }
}