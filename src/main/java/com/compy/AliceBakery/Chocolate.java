package com.compy.AliceBakery;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class Chocolate implements Frosting ,Syrup{
    @Override
    public void getFrostingType() {
        System.out.println("Chocolate frosting");
    }

    @Override
    public void getSyrupType() {
        System.out.println("Brown syrup for chocolate cake");
    }
}
