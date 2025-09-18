package com.example.demo.Example;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URI;
import java.util.concurrent.CountDownLatch;
import java.util.logging.Logger;

import org.glassfish.tyrus.client.ClientManager;

import com.example.demo.server.wsClient;

import jakarta.websocket.ClientEndpoint;
import jakarta.websocket.CloseReason;
import jakarta.websocket.OnClose;
import jakarta.websocket.OnMessage;
import jakarta.websocket.OnOpen;
import jakarta.websocket.Session;

@ClientEndpoint
public class WebSocketClient {
    
    private static CountDownLatch latch;

    private  Logger logger  = Logger.getLogger(this.getClass().getName());



    public static void main(String[] args) {
        
        latch = new CountDownLatch(1);

        ClientManager client = ClientManager.createClient();

        try {
            client.connectToServer(wsClient.class, new URI("ws://localhost:8025/ws/server"));
        }
        catch(Exception e ){
            throw new RuntimeException(e);
        }



    }

    @OnOpen
    public void OnOpen(Session session){
        logger.info("connected" + session.getId());

        try{
            session.getBasicRemote().sendText("start");


        }
        catch(Exception e ){
            throw new RuntimeException(e);
        }


    }

    @OnMessage
    public String OnMessage(String message, Session session ){
        BufferedReader bufferedreader = new BufferedReader(new InputStreamReader(System.in));

        try {
            logger.info(message);
            String userinput = bufferedreader.readLine();
            return userinput;
        }
        catch(Exception e ){
            throw new RuntimeException(e);
        }
    }

    @OnClose
    public void OnClose(Session session, CloseReason closeReason){
        logger.info(String.format(session.getId(), closeReason));

        latch.countDown();
    }



    
}
