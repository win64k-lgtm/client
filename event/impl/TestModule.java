package me.watch.client.module.impl;

import me.watch.client.module.Category;
import me.watch.client.module.Module;

public class TestModule extends Module {

    public TestModule() {
        super("Test", Category.MISC, 0);
    }

    public void onEnable() {
        System.out.println("TestModule enabled");
    }

    public void onTick() {
        // cuidado com spam
    }
}