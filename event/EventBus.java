package me.watch.client.event;

import java.lang.reflect.Method;
import java.util.*;


public class EventBus {

    private final Map<Class, List<MethodData>> registry =
            new HashMap<Class, List<MethodData>>();

    public void register(Object obj) {
        Method[] methods = obj.getClass().getDeclaredMethods();

        for (int i = 0; i < methods.length; i++) {
            Method method = methods[i];

            if (method.isAnnotationPresent(EventHandler.class)) {
                Class[] params = method.getParameterTypes();
                if (params.length != 1) continue;

                Class type = params[0];

                if (!registry.containsKey(type)) {
                    registry.put(type, new ArrayList<MethodData>());
                }

                registry.get(type).add(new MethodData(obj, method));
            }
        }
    }

    public void post(Event event) {
        Class type = event.getClass();

        if (!registry.containsKey(type)) return;

        List list = registry.get(type);
        for (int i = 0; i < list.size(); i++) {
            MethodData data = (MethodData) list.get(i);
            try {
                data.method.invoke(data.source, event);
            } catch (Exception ignored) {}
        }
    }

    private static class MethodData {
        final Object source;
        final Method method;

        MethodData(Object source, Method method) {
            this.source = source;
            this.method = method;
            this.method.setAccessible(true);
        }
    }
}