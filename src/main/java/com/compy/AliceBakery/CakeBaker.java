package com.compy.AliceBakery;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class CakeBaker {

    @Autowired
    Frosting f;

    @Autowired
    Syrup s;

    public void bakeCake(){
        s.getSyrupType();
        f.getFrostingType();
    }
}
