package ru.netology;

import org.apache.catalina.connector.Connector;
import org.apache.catalina.startup.Tomcat;

import java.io.File;

public class TomcatLauncher {
    public static void main(String[] args) throws Exception {
        Tomcat tomcat = new Tomcat();
        tomcat.setPort(8080);


        Connector connector = new Connector("HTTP/1.1");
        connector.setPort(8080);
        connector.setProperty("address", "localhost");
        tomcat.getService().addConnector(connector);
        tomcat.setConnector(connector);


        String webAppDir = "src/main/webapp";
        tomcat.addWebapp("", new File(webAppDir).getAbsolutePath());

        // Лог
        System.out.println("WebApp location: " + new File(webAppDir).getAbsolutePath());
        System.out.println("Starting Tomcat on http://localhost:8080");

        // Запуск
        tomcat.start();
        System.out.println("Запуск на порте 8080");
        System.out.println("Ожидание ...");
        tomcat.getServer().await();
    }
}