package com.chandu.whiteboard;

import java.util.*;

public class WhiteboardRegistry {

    private final List<Plugin> plugins = new ArrayList<>();

    public void register(Plugin plugin){
        plugins.add(plugin);
        System.out.println("Plugin Registered!");
    }

    public void unregister(Plugin plugin){
        plugins.remove(plugin);
        System.out.println("Plugin Unregistered!");


    }

    public void executeAll(){
        for(Plugin plugin : plugins){
            plugin.execute();
        }
    }


  }





