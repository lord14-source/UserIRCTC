package org.example.utility;

import java.io.Serializable;

public enum Constants implements Serializable {

SUCCESS("success");


    private final String value;
    Constants(String value){
this.value=value;
    }

public String getValue(){
        return value;
}


}

