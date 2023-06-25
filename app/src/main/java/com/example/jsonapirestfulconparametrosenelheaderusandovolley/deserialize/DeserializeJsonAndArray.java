package com.example.jsonapirestfulconparametrosenelheaderusandovolley.deserialize;

import android.util.Log;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class DeserializeJsonAndArray {

    JSONObject objectJson;
    JSONArray arrayJson;
    public List<ProductosApi> lstproductosApi;
    private UserApi userApi;
    private String json;

    public DeserializeJsonAndArray(String json)
    {
        this.json=json;
        try {
            objectJson = new JSONObject(getJson());
        }catch (Exception ex){
            Log.i("Error",ex.getMessage());
        }
    }



    public void setUserApi() { //
        try {
            userApi = new UserApi(objectJson.getString(keys.tipo_id),
                                            objectJson.getString(keys.user),
                                            objectJson.getString(keys.access_token));
        }catch (Exception ex){
            Log.i("Error",ex.getMessage());
        }
    }

    public void setProducts()
    {
        try{
            objectJson = new JSONObject(getJson());
            arrayJson=objectJson.getJSONArray(keys.productos);
            lstproductosApi=new ArrayList();
            for(int x=0;x<arrayJson.length();x++)
            {
                JSONObject jsonAux=arrayJson.getJSONObject(x);
                lstproductosApi.add(new ProductosApi(jsonAux.getString(keys.id),
                        jsonAux.getString(keys.descripcion)));
            }
        }
        catch (Exception ex){
            Log.i("Error",ex.getMessage());
        }
    }


    public UserApi getUserApi() {
        return userApi;
    }

    public String getJson() {
        return json;
    }

    public void setJson(String json) {
        this.json = json;
    }
}

