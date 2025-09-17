package org.sunil.didemo;


import org.springframework.stereotype.Component;


@Component
public class Desktop implements Computer {

    @Override
    public void compile(){
        System.out.println("Code compiled with 404 bugs but faster");
    }
}
