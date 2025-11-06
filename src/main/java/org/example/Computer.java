package org.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Computer {
    @Autowired
    private CPU cpu;

    @Autowired
    private RAM ram;

    @Autowired
    private Storage storage;

    public void start(){
        cpu.startCPU();
        ram.loadRAM();
        storage.mountStorage();
    }
}
