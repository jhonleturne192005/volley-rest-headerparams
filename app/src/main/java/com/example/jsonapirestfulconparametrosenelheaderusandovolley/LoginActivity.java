package com.example.jsonapirestfulconparametrosenelheaderusandovolley;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import com.example.jsonapirestfulconparametrosenelheaderusandovolley.deserialize.DeserializeJsonAndArray;
import com.example.jsonapirestfulconparametrosenelheaderusandovolley.deserialize.ProductosApi;
import com.example.jsonapirestfulconparametrosenelheaderusandovolley.deserialize.UserApi;
import com.example.jsonapirestfulconparametrosenelheaderusandovolley.deserialize.keys;
import com.example.jsonapirestfulconparametrosenelheaderusandovolley.volleyRequest.volleyRequest;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.textfield.TextInputEditText;

public class LoginActivity extends AppCompatActivity {

    private TextInputEditText txtCorreo;
    private TextInputEditText txtPassword;
    private Button btnLogin;
    private FloatingActionButton btnPassword;
    private TextView txtResult;
    private volleyRequest volleyRequesta;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        initComponents();
        EventBoton();
    }


    public void ThreadResponse() throws InterruptedException {
        Log.i("responseData","holiiii");
        Thread threadResponse=new Thread(new Runnable() {
            @Override
            public void run() {
                try {
                    while (volleyRequesta.getResponse()== "") {
                        Log.i("responseData", "Getting data from " + volleyRequesta.getUrl());
                        Thread.sleep(500);
                    }
                    if(volleyRequesta.getResponse()!=keys.ErrorData) {
                        Log.i("responseData", volleyRequesta.getResponse());
                        DeserializeJsonAndArray jsonUser = new DeserializeJsonAndArray(volleyRequesta.getResponse());
                        jsonUser.setUserApi();
                        LoginActivity.this.txtResult.setText("Inicio correcto");
                        LoginActivity.this.txtResult.setTextColor(getResources().getColor(R.color.verde));

                        ChangeView(jsonUser.getUserApi());

                    }else {
                        LoginActivity.this.txtResult.setText("Error Contraseña o Correo incorrectas");
                        LoginActivity.this.txtResult.setTextColor(getResources().getColor(R.color.rojo));
                    }


                }catch (Exception ex){
                    Log.i("responseData",ex.getMessage());
                }
            }
        });
        threadResponse.start();
    }

    private void initComponents(){
        txtCorreo=findViewById(R.id.txtCorreo);
        txtPassword=findViewById(R.id.txtPassword);
        btnLogin=findViewById(R.id.btnlogin);
        txtResult= findViewById(R.id.txtError);
    }


    private void EventBoton(){
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Log.i("correo",txtCorreo.getText().toString());
                try {
                    Log.i("responseData","holiiii");
                    volleyRequesta = new volleyRequest(LoginActivity.this,
                            "https://api.uealecpeterson.net/public/login","");
                    volleyRequesta.setCorreo(txtCorreo.getText().toString());
                    volleyRequesta.setClave(txtPassword.getText().toString());
                    volleyRequesta.getVolletRequestPOST();
                    ThreadResponse();
                }catch (Exception ex){
                    Log.i("Error",ex.getMessage());
                }
            }
        });
    }


    private void ChangeView(UserApi user)
    {
        Intent intent=new Intent(this, data_result.class);
        Bundle bundle=new Bundle();
        bundle.putSerializable(keys.KeyObject,user);
        intent.putExtras(bundle);
        startActivity(intent);
    }




}