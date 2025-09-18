package com.example.demo.server;

import java.util.logging.Logger;

import jakarta.websocket.CloseReason;
import jakarta.websocket.OnClose;
import jakarta.websocket.OnError;
import jakarta.websocket.OnMessage;
import jakarta.websocket.OnOpen;
import jakarta.websocket.Session;
import jakarta.websocket.server.ServerEndpoint;

@ServerEndpoint(value= "/server")
public class wsServer {
    
    private Logger logger = Logger.getLogger(this.getClass().getName());

    @OnOpen
    public void OnOpen(Session session) {
        logger.info(session.getId());
    }

    @OnMessage
    public void onMessage(Session session, String message){

        try {
            for(Session sess : session.getOpenSessions()){
                if(sess.isOpen()){
                    sess.getBasicRemote().sendText(message + sess.getId());
                }
        } 
    }
        catch (Exception e) {
            // throw new RuntimeException(e);
            logger.info(e.getMessage());
        }
    }

    @OnClose
    public void onClose(Session session , CloseReason closeReason){
        logger.info(String.format(session.getId(), closeReason));
    }

    @OnError
    public void error(Session session , Throwable error){
        logger.info("error");
        logger.info(session.getId());
        
    }




}
