package spring.grpc.sandbox.server;

import io.grpc.stub.StreamObserver;
import org.springframework.grpc.server.service.GrpcService;
import spring.grpc.sandbox.server.generated.UserRequest;
import spring.grpc.sandbox.server.generated.UserResponse;
import spring.grpc.sandbox.server.generated.UserServiceGrpc;

@GrpcService
public class UserServiceImpl extends UserServiceGrpc.UserServiceImplBase {
    @Override
    public void getUser(UserRequest request, StreamObserver<UserResponse> response){
        response.onNext(
                UserResponse.newBuilder()
                        .setId(request.getId())
                        .setName("Name")
                        .setEmail("email@email.com")
                        .build()
        );
        response.onCompleted();
    }
}
