package com.sui.rpc.v2;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.55.1)",
    comments = "Source: sui/rpc/v2/move_package_service.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class MovePackageServiceGrpc {

  private MovePackageServiceGrpc() {}

  public static final String SERVICE_NAME = "sui.rpc.v2.MovePackageService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.sui.rpc.v2.MovePackageServiceProto.GetPackageRequest,
      com.sui.rpc.v2.MovePackageServiceProto.GetPackageResponse> getGetPackageMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetPackage",
      requestType = com.sui.rpc.v2.MovePackageServiceProto.GetPackageRequest.class,
      responseType = com.sui.rpc.v2.MovePackageServiceProto.GetPackageResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sui.rpc.v2.MovePackageServiceProto.GetPackageRequest,
      com.sui.rpc.v2.MovePackageServiceProto.GetPackageResponse> getGetPackageMethod() {
    io.grpc.MethodDescriptor<com.sui.rpc.v2.MovePackageServiceProto.GetPackageRequest, com.sui.rpc.v2.MovePackageServiceProto.GetPackageResponse> getGetPackageMethod;
    if ((getGetPackageMethod = MovePackageServiceGrpc.getGetPackageMethod) == null) {
      synchronized (MovePackageServiceGrpc.class) {
        if ((getGetPackageMethod = MovePackageServiceGrpc.getGetPackageMethod) == null) {
          MovePackageServiceGrpc.getGetPackageMethod = getGetPackageMethod =
              io.grpc.MethodDescriptor.<com.sui.rpc.v2.MovePackageServiceProto.GetPackageRequest, com.sui.rpc.v2.MovePackageServiceProto.GetPackageResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetPackage"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sui.rpc.v2.MovePackageServiceProto.GetPackageRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sui.rpc.v2.MovePackageServiceProto.GetPackageResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MovePackageServiceMethodDescriptorSupplier("GetPackage"))
              .build();
        }
      }
    }
    return getGetPackageMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sui.rpc.v2.MovePackageServiceProto.GetDatatypeRequest,
      com.sui.rpc.v2.MovePackageServiceProto.GetDatatypeResponse> getGetDatatypeMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetDatatype",
      requestType = com.sui.rpc.v2.MovePackageServiceProto.GetDatatypeRequest.class,
      responseType = com.sui.rpc.v2.MovePackageServiceProto.GetDatatypeResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sui.rpc.v2.MovePackageServiceProto.GetDatatypeRequest,
      com.sui.rpc.v2.MovePackageServiceProto.GetDatatypeResponse> getGetDatatypeMethod() {
    io.grpc.MethodDescriptor<com.sui.rpc.v2.MovePackageServiceProto.GetDatatypeRequest, com.sui.rpc.v2.MovePackageServiceProto.GetDatatypeResponse> getGetDatatypeMethod;
    if ((getGetDatatypeMethod = MovePackageServiceGrpc.getGetDatatypeMethod) == null) {
      synchronized (MovePackageServiceGrpc.class) {
        if ((getGetDatatypeMethod = MovePackageServiceGrpc.getGetDatatypeMethod) == null) {
          MovePackageServiceGrpc.getGetDatatypeMethod = getGetDatatypeMethod =
              io.grpc.MethodDescriptor.<com.sui.rpc.v2.MovePackageServiceProto.GetDatatypeRequest, com.sui.rpc.v2.MovePackageServiceProto.GetDatatypeResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetDatatype"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sui.rpc.v2.MovePackageServiceProto.GetDatatypeRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sui.rpc.v2.MovePackageServiceProto.GetDatatypeResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MovePackageServiceMethodDescriptorSupplier("GetDatatype"))
              .build();
        }
      }
    }
    return getGetDatatypeMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sui.rpc.v2.MovePackageServiceProto.GetFunctionRequest,
      com.sui.rpc.v2.MovePackageServiceProto.GetFunctionResponse> getGetFunctionMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "GetFunction",
      requestType = com.sui.rpc.v2.MovePackageServiceProto.GetFunctionRequest.class,
      responseType = com.sui.rpc.v2.MovePackageServiceProto.GetFunctionResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sui.rpc.v2.MovePackageServiceProto.GetFunctionRequest,
      com.sui.rpc.v2.MovePackageServiceProto.GetFunctionResponse> getGetFunctionMethod() {
    io.grpc.MethodDescriptor<com.sui.rpc.v2.MovePackageServiceProto.GetFunctionRequest, com.sui.rpc.v2.MovePackageServiceProto.GetFunctionResponse> getGetFunctionMethod;
    if ((getGetFunctionMethod = MovePackageServiceGrpc.getGetFunctionMethod) == null) {
      synchronized (MovePackageServiceGrpc.class) {
        if ((getGetFunctionMethod = MovePackageServiceGrpc.getGetFunctionMethod) == null) {
          MovePackageServiceGrpc.getGetFunctionMethod = getGetFunctionMethod =
              io.grpc.MethodDescriptor.<com.sui.rpc.v2.MovePackageServiceProto.GetFunctionRequest, com.sui.rpc.v2.MovePackageServiceProto.GetFunctionResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "GetFunction"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sui.rpc.v2.MovePackageServiceProto.GetFunctionRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sui.rpc.v2.MovePackageServiceProto.GetFunctionResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MovePackageServiceMethodDescriptorSupplier("GetFunction"))
              .build();
        }
      }
    }
    return getGetFunctionMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sui.rpc.v2.MovePackageServiceProto.ListPackageVersionsRequest,
      com.sui.rpc.v2.MovePackageServiceProto.ListPackageVersionsResponse> getListPackageVersionsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "ListPackageVersions",
      requestType = com.sui.rpc.v2.MovePackageServiceProto.ListPackageVersionsRequest.class,
      responseType = com.sui.rpc.v2.MovePackageServiceProto.ListPackageVersionsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.UNARY)
  public static io.grpc.MethodDescriptor<com.sui.rpc.v2.MovePackageServiceProto.ListPackageVersionsRequest,
      com.sui.rpc.v2.MovePackageServiceProto.ListPackageVersionsResponse> getListPackageVersionsMethod() {
    io.grpc.MethodDescriptor<com.sui.rpc.v2.MovePackageServiceProto.ListPackageVersionsRequest, com.sui.rpc.v2.MovePackageServiceProto.ListPackageVersionsResponse> getListPackageVersionsMethod;
    if ((getListPackageVersionsMethod = MovePackageServiceGrpc.getListPackageVersionsMethod) == null) {
      synchronized (MovePackageServiceGrpc.class) {
        if ((getListPackageVersionsMethod = MovePackageServiceGrpc.getListPackageVersionsMethod) == null) {
          MovePackageServiceGrpc.getListPackageVersionsMethod = getListPackageVersionsMethod =
              io.grpc.MethodDescriptor.<com.sui.rpc.v2.MovePackageServiceProto.ListPackageVersionsRequest, com.sui.rpc.v2.MovePackageServiceProto.ListPackageVersionsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.UNARY)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "ListPackageVersions"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sui.rpc.v2.MovePackageServiceProto.ListPackageVersionsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sui.rpc.v2.MovePackageServiceProto.ListPackageVersionsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new MovePackageServiceMethodDescriptorSupplier("ListPackageVersions"))
              .build();
        }
      }
    }
    return getListPackageVersionsMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static MovePackageServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MovePackageServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MovePackageServiceStub>() {
        @java.lang.Override
        public MovePackageServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MovePackageServiceStub(channel, callOptions);
        }
      };
    return MovePackageServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static MovePackageServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MovePackageServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MovePackageServiceBlockingStub>() {
        @java.lang.Override
        public MovePackageServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MovePackageServiceBlockingStub(channel, callOptions);
        }
      };
    return MovePackageServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static MovePackageServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<MovePackageServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<MovePackageServiceFutureStub>() {
        @java.lang.Override
        public MovePackageServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new MovePackageServiceFutureStub(channel, callOptions);
        }
      };
    return MovePackageServiceFutureStub.newStub(factory, channel);
  }

  /**
   */
  public interface AsyncService {

    /**
     */
    default void getPackage(com.sui.rpc.v2.MovePackageServiceProto.GetPackageRequest request,
        io.grpc.stub.StreamObserver<com.sui.rpc.v2.MovePackageServiceProto.GetPackageResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetPackageMethod(), responseObserver);
    }

    /**
     */
    default void getDatatype(com.sui.rpc.v2.MovePackageServiceProto.GetDatatypeRequest request,
        io.grpc.stub.StreamObserver<com.sui.rpc.v2.MovePackageServiceProto.GetDatatypeResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetDatatypeMethod(), responseObserver);
    }

    /**
     */
    default void getFunction(com.sui.rpc.v2.MovePackageServiceProto.GetFunctionRequest request,
        io.grpc.stub.StreamObserver<com.sui.rpc.v2.MovePackageServiceProto.GetFunctionResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getGetFunctionMethod(), responseObserver);
    }

    /**
     */
    default void listPackageVersions(com.sui.rpc.v2.MovePackageServiceProto.ListPackageVersionsRequest request,
        io.grpc.stub.StreamObserver<com.sui.rpc.v2.MovePackageServiceProto.ListPackageVersionsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getListPackageVersionsMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service MovePackageService.
   */
  public static abstract class MovePackageServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return MovePackageServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service MovePackageService.
   */
  public static final class MovePackageServiceStub
      extends io.grpc.stub.AbstractAsyncStub<MovePackageServiceStub> {
    private MovePackageServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MovePackageServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MovePackageServiceStub(channel, callOptions);
    }

    /**
     */
    public void getPackage(com.sui.rpc.v2.MovePackageServiceProto.GetPackageRequest request,
        io.grpc.stub.StreamObserver<com.sui.rpc.v2.MovePackageServiceProto.GetPackageResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetPackageMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getDatatype(com.sui.rpc.v2.MovePackageServiceProto.GetDatatypeRequest request,
        io.grpc.stub.StreamObserver<com.sui.rpc.v2.MovePackageServiceProto.GetDatatypeResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetDatatypeMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void getFunction(com.sui.rpc.v2.MovePackageServiceProto.GetFunctionRequest request,
        io.grpc.stub.StreamObserver<com.sui.rpc.v2.MovePackageServiceProto.GetFunctionResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getGetFunctionMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     */
    public void listPackageVersions(com.sui.rpc.v2.MovePackageServiceProto.ListPackageVersionsRequest request,
        io.grpc.stub.StreamObserver<com.sui.rpc.v2.MovePackageServiceProto.ListPackageVersionsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncUnaryCall(
          getChannel().newCall(getListPackageVersionsMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service MovePackageService.
   */
  public static final class MovePackageServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<MovePackageServiceBlockingStub> {
    private MovePackageServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MovePackageServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MovePackageServiceBlockingStub(channel, callOptions);
    }

    /**
     */
    public com.sui.rpc.v2.MovePackageServiceProto.GetPackageResponse getPackage(com.sui.rpc.v2.MovePackageServiceProto.GetPackageRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetPackageMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.sui.rpc.v2.MovePackageServiceProto.GetDatatypeResponse getDatatype(com.sui.rpc.v2.MovePackageServiceProto.GetDatatypeRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetDatatypeMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.sui.rpc.v2.MovePackageServiceProto.GetFunctionResponse getFunction(com.sui.rpc.v2.MovePackageServiceProto.GetFunctionRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getGetFunctionMethod(), getCallOptions(), request);
    }

    /**
     */
    public com.sui.rpc.v2.MovePackageServiceProto.ListPackageVersionsResponse listPackageVersions(com.sui.rpc.v2.MovePackageServiceProto.ListPackageVersionsRequest request) {
      return io.grpc.stub.ClientCalls.blockingUnaryCall(
          getChannel(), getListPackageVersionsMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service MovePackageService.
   */
  public static final class MovePackageServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<MovePackageServiceFutureStub> {
    private MovePackageServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected MovePackageServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new MovePackageServiceFutureStub(channel, callOptions);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sui.rpc.v2.MovePackageServiceProto.GetPackageResponse> getPackage(
        com.sui.rpc.v2.MovePackageServiceProto.GetPackageRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetPackageMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sui.rpc.v2.MovePackageServiceProto.GetDatatypeResponse> getDatatype(
        com.sui.rpc.v2.MovePackageServiceProto.GetDatatypeRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetDatatypeMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sui.rpc.v2.MovePackageServiceProto.GetFunctionResponse> getFunction(
        com.sui.rpc.v2.MovePackageServiceProto.GetFunctionRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getGetFunctionMethod(), getCallOptions()), request);
    }

    /**
     */
    public com.google.common.util.concurrent.ListenableFuture<com.sui.rpc.v2.MovePackageServiceProto.ListPackageVersionsResponse> listPackageVersions(
        com.sui.rpc.v2.MovePackageServiceProto.ListPackageVersionsRequest request) {
      return io.grpc.stub.ClientCalls.futureUnaryCall(
          getChannel().newCall(getListPackageVersionsMethod(), getCallOptions()), request);
    }
  }

  private static final int METHODID_GET_PACKAGE = 0;
  private static final int METHODID_GET_DATATYPE = 1;
  private static final int METHODID_GET_FUNCTION = 2;
  private static final int METHODID_LIST_PACKAGE_VERSIONS = 3;

  private static final class MethodHandlers<Req, Resp> implements
      io.grpc.stub.ServerCalls.UnaryMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ServerStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.ClientStreamingMethod<Req, Resp>,
      io.grpc.stub.ServerCalls.BidiStreamingMethod<Req, Resp> {
    private final AsyncService serviceImpl;
    private final int methodId;

    MethodHandlers(AsyncService serviceImpl, int methodId) {
      this.serviceImpl = serviceImpl;
      this.methodId = methodId;
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public void invoke(Req request, io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        case METHODID_GET_PACKAGE:
          serviceImpl.getPackage((com.sui.rpc.v2.MovePackageServiceProto.GetPackageRequest) request,
              (io.grpc.stub.StreamObserver<com.sui.rpc.v2.MovePackageServiceProto.GetPackageResponse>) responseObserver);
          break;
        case METHODID_GET_DATATYPE:
          serviceImpl.getDatatype((com.sui.rpc.v2.MovePackageServiceProto.GetDatatypeRequest) request,
              (io.grpc.stub.StreamObserver<com.sui.rpc.v2.MovePackageServiceProto.GetDatatypeResponse>) responseObserver);
          break;
        case METHODID_GET_FUNCTION:
          serviceImpl.getFunction((com.sui.rpc.v2.MovePackageServiceProto.GetFunctionRequest) request,
              (io.grpc.stub.StreamObserver<com.sui.rpc.v2.MovePackageServiceProto.GetFunctionResponse>) responseObserver);
          break;
        case METHODID_LIST_PACKAGE_VERSIONS:
          serviceImpl.listPackageVersions((com.sui.rpc.v2.MovePackageServiceProto.ListPackageVersionsRequest) request,
              (io.grpc.stub.StreamObserver<com.sui.rpc.v2.MovePackageServiceProto.ListPackageVersionsResponse>) responseObserver);
          break;
        default:
          throw new AssertionError();
      }
    }

    @java.lang.Override
    @java.lang.SuppressWarnings("unchecked")
    public io.grpc.stub.StreamObserver<Req> invoke(
        io.grpc.stub.StreamObserver<Resp> responseObserver) {
      switch (methodId) {
        default:
          throw new AssertionError();
      }
    }
  }

  public static final io.grpc.ServerServiceDefinition bindService(AsyncService service) {
    return io.grpc.ServerServiceDefinition.builder(getServiceDescriptor())
        .addMethod(
          getGetPackageMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.sui.rpc.v2.MovePackageServiceProto.GetPackageRequest,
              com.sui.rpc.v2.MovePackageServiceProto.GetPackageResponse>(
                service, METHODID_GET_PACKAGE)))
        .addMethod(
          getGetDatatypeMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.sui.rpc.v2.MovePackageServiceProto.GetDatatypeRequest,
              com.sui.rpc.v2.MovePackageServiceProto.GetDatatypeResponse>(
                service, METHODID_GET_DATATYPE)))
        .addMethod(
          getGetFunctionMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.sui.rpc.v2.MovePackageServiceProto.GetFunctionRequest,
              com.sui.rpc.v2.MovePackageServiceProto.GetFunctionResponse>(
                service, METHODID_GET_FUNCTION)))
        .addMethod(
          getListPackageVersionsMethod(),
          io.grpc.stub.ServerCalls.asyncUnaryCall(
            new MethodHandlers<
              com.sui.rpc.v2.MovePackageServiceProto.ListPackageVersionsRequest,
              com.sui.rpc.v2.MovePackageServiceProto.ListPackageVersionsResponse>(
                service, METHODID_LIST_PACKAGE_VERSIONS)))
        .build();
  }

  private static abstract class MovePackageServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    MovePackageServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.sui.rpc.v2.MovePackageServiceProto.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("MovePackageService");
    }
  }

  private static final class MovePackageServiceFileDescriptorSupplier
      extends MovePackageServiceBaseDescriptorSupplier {
    MovePackageServiceFileDescriptorSupplier() {}
  }

  private static final class MovePackageServiceMethodDescriptorSupplier
      extends MovePackageServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    MovePackageServiceMethodDescriptorSupplier(String methodName) {
      this.methodName = methodName;
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.MethodDescriptor getMethodDescriptor() {
      return getServiceDescriptor().findMethodByName(methodName);
    }
  }

  private static volatile io.grpc.ServiceDescriptor serviceDescriptor;

  public static io.grpc.ServiceDescriptor getServiceDescriptor() {
    io.grpc.ServiceDescriptor result = serviceDescriptor;
    if (result == null) {
      synchronized (MovePackageServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new MovePackageServiceFileDescriptorSupplier())
              .addMethod(getGetPackageMethod())
              .addMethod(getGetDatatypeMethod())
              .addMethod(getGetFunctionMethod())
              .addMethod(getListPackageVersionsMethod())
              .build();
        }
      }
    }
    return result;
  }
}
