package com.chandu.whiteboard;

public class Main {

    public static void main(String[] args) {

        WhiteboardRegistry registry = new WhiteboardRegistry();

        Plugin helloPlugin = new HelloPlugin();
        Plugin loggingPlugin = new LoggingPlugin();

        registry.register(helloPlugin);
        registry.register(loggingPlugin);

        registry.executeAll();

        registry.unregister(helloPlugin);
        registry.unregister(loggingPlugin);
    }
}