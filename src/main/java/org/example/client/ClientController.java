package org.example.client;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.core.env.Environment;

@RestController
public class ClientController {

    @Value("${app.message:Default Message}")
    private String message;

    @Value("${app.version}")
    private String version;

    private final Environment environment;

    public ClientController(Environment environment) {
        this.environment = environment;
    }

    @GetMapping("/config")
    public String getConfig() {
        return "Message: " + message + ", Version: " + version + ", Port: " + environment.getProperty("server.port");
    }
}
