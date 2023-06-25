package com.example.jsonapirestfulconparametrosenelheaderusandovolley.deserialize;

import java.io.Serializable;

public class UserApi implements Serializable {

    private String tipo_id;
    private String user;
    private String access_token;

    public UserApi(String tipo_id,String user,String access_token)
    {
        this.tipo_id=tipo_id;
        this.user=user;
        this.access_token=access_token;
    }

    public UserApi(){}

    public String getTipo_id() {
        return tipo_id;
    }

    public void setTipo_id(String tipo_id) {
        this.tipo_id = tipo_id;
    }

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public String getAccess_token() {
        return access_token;
    }

    public void setAccess_token(String access_token) {
        this.access_token = access_token;
    }
}
