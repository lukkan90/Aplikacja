package io.github.mat3e;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Optional;

@WebServlet(name ="Hello",urlPatterns ={"/api/*"} )
public class HelloServlet extends HttpServlet {
    private static final String NAME_PARAM="name";
    private final Logger logger = LoggerFactory.getLogger(HelloServlet.class);
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
      logger.info("got Request with param"+ req.getParameterMap());
      var parameter= Optional.ofNullable(req.getParameter(NAME_PARAM)).orElse("World");
        resp.setContentType("text/plain;charset=UTF-8");
        resp.getWriter().write("Cześć "+parameter);

    }
}
