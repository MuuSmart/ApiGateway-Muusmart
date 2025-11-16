package upc.edu.muusmart.apigateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point for the MuuSmart API Gateway.
 *
 * <p>This service acts as a single entrypoint for all other microservices in the
 * MuuSmart platform. It routes incoming requests to the appropriate backend
 * services (IAM, Animal and Health) and performs JWT validation on any
 * authenticated endpoints. By centralising cross‑cutting concerns such as
 * authentication, the gateway simplifies the client architecture and lays
 * the groundwork for future service discovery via Eureka.</p>
 */
@SpringBootApplication
public class ApiGatewayApplication {

    public static void main(String[] args) {
        SpringApplication.run(ApiGatewayApplication.class, args);
    }
}