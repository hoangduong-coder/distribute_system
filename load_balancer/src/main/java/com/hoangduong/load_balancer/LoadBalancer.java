package com.hoangduong.load_balancer;
import java.util.ArrayList;
import java.util.List;

public class LoadBalancer {
    private List<Server> servers;
    private String algorithmType;
    private int currentIndex;

    public LoadBalancer(String algorithmType) {
        this.servers = new ArrayList<Server>();
        this.algorithmType = algorithmType;
        this.currentIndex = 0;
    }

    public String getAlgorithmType() {
        return algorithmType;
    }

    public void setAlgorithmType(String algorithmType) {
        this.algorithmType = algorithmType;
    }
    
    public void addServer(Server newServer) {
        servers.add(newServer);
    }
    
    public void checkServerHealth() {
        if (servers.isEmpty()) {
            System.out.println("No available servers!");
        } else {
            int queueNo = 0;
            while (queueNo < servers.size()) {
                Server selectedServer = servers.get(queueNo);
                selectedServer.healthCheck();
                queueNo++;
            }
        }
    }
    
    public void distributeRequest(String request) {
        if (servers.isEmpty()) {
            System.out.println("No available servers!");
        } else {
            int attempt = 0;
            while(attempt < servers.size()) {
                Server selectedServer = servers.get(currentIndex);
                currentIndex = (currentIndex + 1) % servers.size();
                
                if (selectedServer.getAvailable()) {
                    selectedServer.handleRequest(request);
                    return;
                }
                
                attempt++;
            }
        }
        
        System.out.println("No available servers to handle request: " + request);
    }
}