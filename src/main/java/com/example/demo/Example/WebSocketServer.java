package com.example.demo.Example;

import java.io.BufferedReader;
import java.io.InputStreamReader;

import javax.management.RuntimeErrorException;

import org.glassfish.tyrus.server.Server;

import com.example.demo.server.wsServer;

public class WebSocketServer {
    
    public static void main(String[] args) {
        runserver();
    }

    public static void runserver(){

        Server server = new Server("localhost" , 8025, "/ws" , null, wsServer.class);

        try {
            server.start();
            BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

            System.out.println("press to stop the server");

            reader.readLine();
        }
        catch (Exception e ){
            throw new RuntimeException(e);
        }
        finally{
            server.stop();
        }

    }
}
