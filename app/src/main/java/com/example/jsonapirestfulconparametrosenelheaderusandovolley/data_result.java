package com.example.jsonapirestfulconparametrosenelheaderusandovolley;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;

import com.example.jsonapirestfulconparametrosenelheaderusandovolley.deserialize.DeserializeJsonAndArray;
import com.example.jsonapirestfulconparametrosenelheaderusandovolley.deserialize.UserApi;
import com.example.jsonapirestfulconparametrosenelheaderusandovolley.deserialize.keys;
import com.example.jsonapirestfulconparametrosenelheaderusandovolley.volleyRequest.volleyRequest;

public class data_result extends AppCompatActivity {
    private TextView txtResul;
    private UserApi userapi;
    private volleyRequest volleyRequesta;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_data_result);
        initComponent();
        getBundleData();
        getProductsApi();
    }

    private void initComponent()
    {
        txtResul=findViewById(R.id.txtResultApi);
    }

    private void getBundleData()
    {
        Bundle bundle=this.getIntent().getExtras();
        userapi=(UserApi) bundle.getSerializable(keys.KeyObject);
        Log.i("Token",userapi.getAccess_token());
    }


    private void getProductsApi()
    {
        try{
            volleyRequesta = new volleyRequest(data_result.this,
                    "https://api.uealecpeterson.net/public/productos/search",userapi.getAccess_token());
            volleyRequesta.getVolletRequestPOST();
            ThreadResponse();
        }catch (Exception ex)
        {
            Log.i("Error",ex.getMessage());
        }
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
                        DeserializeJsonAndArray jsonProduc = new DeserializeJsonAndArray(volleyRequesta.getResponse());
                        jsonProduc.setProducts();
                        for(int x=0;x<jsonProduc.lstproductosApi.size();x++)
                        {
                            txtResul.append(jsonProduc.lstproductosApi.get(x).getId()+" - "
                                    +jsonProduc.lstproductosApi.get(x).getDescripcion()+"\n");
                        }
                    }
                }catch (Exception ex){
                    Log.i("responseData",ex.getMessage());
                }
            }
        });
        threadResponse.start();
    }


}