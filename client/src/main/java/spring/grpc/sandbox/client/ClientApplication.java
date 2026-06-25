package spring.grpc.sandbox.client;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.grpc.client.ImportGrpcClients;
import spring.grpc.sandbox.server.generated.UserRequest;
import spring.grpc.sandbox.server.generated.UserResponse;
import spring.grpc.sandbox.server.generated.UserServiceGrpc;

@SpringBootApplication
@ImportGrpcClients(target = "users", types = UserServiceGrpc.UserServiceBlockingStub.class)
public class ClientApplication {

	public static void main(String[] args) {
		SpringApplication.run(ClientApplication.class, args);
	}

	@Bean
	public CommandLineRunner testGRPC(UserServiceGrpc.UserServiceBlockingStub stub) {
		return args -> {
			UserRequest request = UserRequest.newBuilder()
					.setId(1)
					.build();

			UserResponse response = stub.getUser(request);

			System.out.println(response);
		};
	}
}
