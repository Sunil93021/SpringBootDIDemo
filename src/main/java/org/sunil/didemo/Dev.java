package org.sunil.didemo;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Dev {
    @Autowired
    @Qualifier("desktop") //only Desktop bean is injected
    private Computer comp; //Field Injection

//    public Dev(Computer comp) {
//        this.comp = comp;
//    } //Constructor Injection - by default no need of annotation

//    @Autowired
//    public void setcomp(Computer comp) {
//        this.comp = comp;
//    }

    public void coding(){
        System.out.println("I am Coding...");
        comp.compile();
    }
}
