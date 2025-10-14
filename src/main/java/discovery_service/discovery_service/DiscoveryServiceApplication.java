package discovery_service.discovery_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

import io.github.cdimascio.dotenv.Dotenv;

@SpringBootApplication
@EnableEurekaServer
public class DiscoveryServiceApplication {

	public static void main(String[] args) {
		Dotenv env = Dotenv.configure().directory("./discovery-service").filename(".env").ignoreIfMissing().load();

		System.setProperty("HOST_NAME", env.get("HOST_NAME"));
		System.setProperty("PORT", env.get("PORT"));

		SpringApplication.run(DiscoveryServiceApplication.class, args);
	}

}
