package com.hoangduong.load_balancer;

public class Server {
    private String name;
    private boolean isAvailable;
    
    public Server(String name) {
        this.name = name;
        this.isAvailable = true;
    }
    
    public String getName() {
        return name;
    }
    
    public boolean getAvailable() {
        return isAvailable;
    }
    
    public void setAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }
    
    public void healthCheck() {
        if (isAvailable) {
            System.out.println("Server " + name + " is available.");
        } else {
            System.out.println("Server " + name + " is down.");
        }
    }
    
    public void handleRequest(String request) {
        if (isAvailable) {
            System.out.println("Request: \"" + request + "\" is now handled by server \"" + name + "\".");
        } else {
            System.out.println("Server \"" + name + "\" is now unavailable!");
        }
    }
}