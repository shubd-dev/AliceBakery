package com.compy.AliceBakery;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
public class Strawberry implements Frosting, Syrup{
    @Override
    public void getFrostingType() {
        System.out.println("Strawberry with white frosting");
    }

    @Override
    public void getSyrupType() {
        System.out.println("Red syrup type");
    }
}
