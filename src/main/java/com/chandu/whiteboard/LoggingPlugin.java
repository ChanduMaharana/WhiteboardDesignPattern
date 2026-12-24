package com.chandu.whiteboard;

public class LoggingPlugin implements Plugin {

    @Override
    public void execute() {
        System.out.println("Logging Plugin Executed!");
    }
}