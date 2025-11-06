package org.example;

import org.springframework.stereotype.Component;

@Component
public class Storage {
    public void mountStorage(){
        System.out.println("Storage mounted...");
    }
}
