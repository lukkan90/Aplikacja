package io.github.mat3e;

import com.sun.jdi.connect.Connector;
import jakarta.servlet.ServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.eclipse.jetty.http.HttpHeader;
import org.eclipse.jetty.io.Content;
import org.eclipse.jetty.server.Handler;
import org.eclipse.jetty.server.Request;
import org.eclipse.jetty.server.Response;
import org.eclipse.jetty.util.Callback;
import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.ee11.webapp.WebAppContext;

import java.nio.file.Path;

/**
 * Hello world!
 */
public class App {
    //        Logger logger = LoggerFactory.getLogger(App.class);
//        logger.info("Hello World");

    //        Connector connector = new ServerConnector(server);
//        server.addConnector(connector);
    public static void main(String[] args) throws Exception {

        var server = new Server(8080);
        var webapp = new WebAppContext();
        webapp.setBaseResourceAsPath(Path.of("src/main/webapp"));
        webapp.setContextPath("/");
        webapp.addServlet(HelloServlet.class, "/api/*");


// Set the Hello World Handler.
        server.setHandler(webapp);
        server.start();
        server.join();
    }
}
