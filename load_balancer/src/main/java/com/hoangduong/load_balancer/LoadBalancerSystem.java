package com.hoangduong.load_balancer;

public class LoadBalancerSystem {
    public static void main(String[] args) {
        LoadBalancer loadBalancer = new LoadBalancer("round_robbin");
        Server server1 = new Server("server_1");
        Server server2 = new Server("server_2");
        Server server3 = new Server("server_3");
        Server server4 = new Server("server_4");
        
        System.out.println("Testing if there is any fake servers.");
        loadBalancer.distributeRequest("First testing!");
        loadBalancer.addServer(server1);
        loadBalancer.addServer(server2);
        loadBalancer.addServer(server3);
        loadBalancer.addServer(server4);
        
        System.out.println("Checking health status:");
        loadBalancer.checkServerHealth();
        server3.setAvailable(false);
        loadBalancer.checkServerHealth();
        
        System.out.println("Task handler");
        server3.setAvailable(true);
        for (int i=0; i<10; i++) {
            String request = "Please handle task " + i;
            loadBalancer.distributeRequest(request);
        }
        
        System.out.println("1 server is down, what happens?");
        server2.setAvailable(false);
        for (int j=0; j<13; j++) {
            String request = "Heavy task " + j;
            loadBalancer.distributeRequest(request);
        }
    }
}
