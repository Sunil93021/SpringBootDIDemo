package org.sunil.didemo;


import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;


@Component
@Primary // if multiple beans detect accept this one
public class Laptop implements Computer {

    @Override
    public void compile(){
        System.out.println("Code compiled with 404 bugs");
    }
}
