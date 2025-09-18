package com.example.demo.server;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.logging.Logger;

import jakarta.websocket.ClientEndpoint;
import jakarta.websocket.CloseReason;
import jakarta.websocket.OnClose;
import jakarta.websocket.OnMessage;
import jakarta.websocket.OnOpen;
import jakarta.websocket.Session;

@ClientEndpoint  //make this a websocket client
public class wsClient {
    private Logger logger = Logger.getLogger(this.getClass().getName());

    @OnOpen
    public void OnOpen(Session session){
        logger.info("connected "+session.getId());

        try {
            session.getBasicRemote().sendText("start");

        }
        catch (IOException e ){
            throw new RuntimeException(e);
        }
    }


    @OnMessage
    public String onMessage(String message , Session session){
        BufferedReader bufferread = new BufferedReader(new InputStreamReader(System.in));
        try {
            logger.info(message);
            String userinput = bufferread.readLine();
            return userinput;
        }
        catch(IOException e){
            throw new RuntimeException(e);
        }
    }

    @OnClose
    public void onClose(Session Session, CloseReason closereason){
        logger.info(String.format("SESSION CLOSED " + Session.getId() + closereason));
    }
}
