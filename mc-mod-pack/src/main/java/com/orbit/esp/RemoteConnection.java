/**
 * 
 */

package com.orbit.esp;

import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

/**==============================================================*
 *                                                               *
 *===============================================================*/

public class RemoteConnection {
    /**
     * 
     */

    private static final int CONNECT_TIMEOUT_MS = 2000;
    private String hostname = "localhost";
    private int port = 9090;

    private Socket esp_socket;
    private OutputStream out_stream;

    public RemoteConnection(){
        if( this.connect() ){
            System.out.println("YAY");
        }
    }

    public Boolean isConnected(){
        return false;
    }

    public Boolean connect(){
        /**
         * 
         */
        try {
            esp_socket = new Socket();
            esp_socket.setTcpNoDelay(true);
            esp_socket.setKeepAlive(true);
            esp_socket.connect(new InetSocketAddress(hostname, port), CONNECT_TIMEOUT_MS);
            out_stream = esp_socket.getOutputStream();

            return true;
        } 
        catch (Exception e) {
            return false;
        }
    }

    public void disconnect(){
        /**
         * 
         */
        if(esp_socket == null){
            return;
        }

        try{
            if(esp_socket != null)
                esp_socket.close();
        }
        catch(Exception ignored){}

        esp_socket = null;
        out_stream = null;
    }

    public Boolean send(String message){
        /**
         * 
         */

        try{
            out_stream.write((message + "\n").getBytes(StandardCharsets.UTF_8));
            out_stream.flush();
        }
        catch(Exception e){
            return false;
        }

        return true;
    }
}
