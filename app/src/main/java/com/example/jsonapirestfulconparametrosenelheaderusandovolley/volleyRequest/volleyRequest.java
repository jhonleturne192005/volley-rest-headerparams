package com.example.jsonapirestfulconparametrosenelheaderusandovolley.volleyRequest;

import android.content.Context;
import android.util.Log;

import androidx.annotation.Nullable;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.example.jsonapirestfulconparametrosenelheaderusandovolley.deserialize.keys;

import java.util.HashMap;
import java.util.Map;

public class volleyRequest {

    //variables globales de clase
    //********************************************
    //private static String correo="carlos@gmail.com";
    //private static String clave="12345678";

    private  String correo="";
    private  String clave="";
    private static String fuente="1";

    private Context context;
    private String url;
    private String response;

    private String token;

    private Boolean band;


//********************************************


    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getClave() {
        return clave;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
    private Context getContext() {
        return context;
    }

    public String getUrl() {
        return url;
    }

    public String getResponse() {
        return response;
    }

    public void setResponse(String response) {
        this.response = response;
    }


    public volleyRequest(Context context, String url, String token) {
        setResponse("");
        this.context=context;
        this.url=url;
        this.token=token;
        Log.i("esteesmetodo",this.token);
        //getVolletRequestPOST();
    }

    public void getVolletRequestPOST(){
        try {
            RequestQueue queue = Volley.newRequestQueue(getContext());
            StringRequest stringRequest = new StringRequest(Request.Method.POST, getUrl(), new Response.Listener<String>() {
                @Override
                public void onResponse(String response) {
                    setResponse(response);
                    Log.i("responseJson",response);
                }
            }, new Response.ErrorListener() {
                @Override
                public void onErrorResponse(VolleyError error){
                    setResponse(keys.ErrorData);
                }
            }) {
                @Nullable
                @Override
                protected Map<String, String> getParams() throws AuthFailureError {  //envio por el body
                    Map<String, String> headerMap = new HashMap<String, String>();
                    headerMap.put("correo", correo);
                    headerMap.put("clave", clave);
                    headerMap.put("fuente", fuente);
                    return headerMap;
                }

                @Override
                public Map<String, String> getHeaders() throws AuthFailureError {  //envio por el header
                    Map<String, String> headerMap = new HashMap<String, String>();
                    if(getToken()!="")
                        headerMap.put("Authorization", "Bearer " + getToken());
                    return headerMap;
                }
            };
            queue.add(stringRequest);
            Log.i("responseJson","termino");
        }
        catch (Exception ex){
            Log.i("error",ex.getMessage());
        }
    }


}
