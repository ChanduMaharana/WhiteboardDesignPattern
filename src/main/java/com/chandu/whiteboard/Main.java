package com.chandu.whiteboard;

public class Main {

    public static void main(String[] args) {

        WhiteboardRegistry registry = new WhiteboardRegistry();

        Plugin helloPlugin = new HelloPlugin();

        registry.register(helloPlugin);

        registry.executeAll();

        registry.unregister(helloPlugin);
    }
}