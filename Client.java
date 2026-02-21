package me.watch.client;

import me.watch.client.event.EventBus;
import me.watch.client.event.impl.TickEvent;
import me.watch.client.module.ModuleManager;
import me.watch.client.module.impl.TestModule; // 👈 FALTAVA ISSO

public class Client {

    public static Client INSTANCE;

    public final EventBus eventBus = new EventBus();
    public final ModuleManager moduleManager = new ModuleManager();

    public void init() {
        System.out.println("[Elixe] Client init");

        // registra o próprio client pra eventos
        eventBus.register(this);

        // registra módulos
        moduleManager.register(new TestModule());
        moduleManager.getModuleByName("Test").setEnabled(true);
    }

    public void onTick() {
        eventBus.post(new TickEvent());
        moduleManager.onTick();
    }
}