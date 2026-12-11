package com.sui.rpc.v2;

import static io.grpc.MethodDescriptor.generateFullMethodName;

/**
 * <pre>
 * SubscriptionService provides filtered, real-time streams of checkpoints,
 * transactions, and events.
 * Each Subscribe API pairs with the LedgerService List API of the same name:
 * requests take the same filter message, and responses carry the same item
 * and watermark shapes with identical cursor semantics.
 * Subscriptions do not support resumption. A new subscription always begins
 * at the current tip of the chain as seen by the server (the latest executed
 * checkpoint). To recover data missed between subscriptions, replay the gap
 * with the paired List API: pass the last received `Watermark.cursor` as
 * `options.after` on the List request (for checkpoints, pass the last
 * received `cursor + 1` as `start_checkpoint`). The List scan reads from the
 * indexed tip, which may trail the subscription's start position; repeat the
 * List call as the index advances until the replay reaches the position
 * established by the subscription's first frame.
 * A subscription behaves like an unbounded ascending scan: every frame
 * carries the subscriber's resume point, and progress advances as
 * checkpoints are fully covered. Two delivery guarantees keep sparse
 * filters live: the first frame on a filtered subscription is a
 * progress-only frame establishing the stream's start position, and
 * progress continues to advance with bounded staleness even when no item
 * matches.
 * Subscription streams have no successful end: they run until cancelled by
 * the client or terminated by the server with a gRPC status.
 * </pre>
 */
@javax.annotation.Generated(
    value = "by gRPC proto compiler (version 1.55.1)",
    comments = "Source: sui/rpc/v2/subscription_service.proto")
@io.grpc.stub.annotations.GrpcGenerated
public final class SubscriptionServiceGrpc {

  private SubscriptionServiceGrpc() {}

  public static final String SERVICE_NAME = "sui.rpc.v2.SubscriptionService";

  // Static method descriptors that strictly reflect the proto.
  private static volatile io.grpc.MethodDescriptor<com.sui.rpc.v2.SubscriptionServiceProto.SubscribeCheckpointsRequest,
      com.sui.rpc.v2.SubscriptionServiceProto.SubscribeCheckpointsResponse> getSubscribeCheckpointsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SubscribeCheckpoints",
      requestType = com.sui.rpc.v2.SubscriptionServiceProto.SubscribeCheckpointsRequest.class,
      responseType = com.sui.rpc.v2.SubscriptionServiceProto.SubscribeCheckpointsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<com.sui.rpc.v2.SubscriptionServiceProto.SubscribeCheckpointsRequest,
      com.sui.rpc.v2.SubscriptionServiceProto.SubscribeCheckpointsResponse> getSubscribeCheckpointsMethod() {
    io.grpc.MethodDescriptor<com.sui.rpc.v2.SubscriptionServiceProto.SubscribeCheckpointsRequest, com.sui.rpc.v2.SubscriptionServiceProto.SubscribeCheckpointsResponse> getSubscribeCheckpointsMethod;
    if ((getSubscribeCheckpointsMethod = SubscriptionServiceGrpc.getSubscribeCheckpointsMethod) == null) {
      synchronized (SubscriptionServiceGrpc.class) {
        if ((getSubscribeCheckpointsMethod = SubscriptionServiceGrpc.getSubscribeCheckpointsMethod) == null) {
          SubscriptionServiceGrpc.getSubscribeCheckpointsMethod = getSubscribeCheckpointsMethod =
              io.grpc.MethodDescriptor.<com.sui.rpc.v2.SubscriptionServiceProto.SubscribeCheckpointsRequest, com.sui.rpc.v2.SubscriptionServiceProto.SubscribeCheckpointsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SubscribeCheckpoints"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sui.rpc.v2.SubscriptionServiceProto.SubscribeCheckpointsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sui.rpc.v2.SubscriptionServiceProto.SubscribeCheckpointsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new SubscriptionServiceMethodDescriptorSupplier("SubscribeCheckpoints"))
              .build();
        }
      }
    }
    return getSubscribeCheckpointsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sui.rpc.v2.SubscriptionServiceProto.SubscribeTransactionsRequest,
      com.sui.rpc.v2.SubscriptionServiceProto.SubscribeTransactionsResponse> getSubscribeTransactionsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SubscribeTransactions",
      requestType = com.sui.rpc.v2.SubscriptionServiceProto.SubscribeTransactionsRequest.class,
      responseType = com.sui.rpc.v2.SubscriptionServiceProto.SubscribeTransactionsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<com.sui.rpc.v2.SubscriptionServiceProto.SubscribeTransactionsRequest,
      com.sui.rpc.v2.SubscriptionServiceProto.SubscribeTransactionsResponse> getSubscribeTransactionsMethod() {
    io.grpc.MethodDescriptor<com.sui.rpc.v2.SubscriptionServiceProto.SubscribeTransactionsRequest, com.sui.rpc.v2.SubscriptionServiceProto.SubscribeTransactionsResponse> getSubscribeTransactionsMethod;
    if ((getSubscribeTransactionsMethod = SubscriptionServiceGrpc.getSubscribeTransactionsMethod) == null) {
      synchronized (SubscriptionServiceGrpc.class) {
        if ((getSubscribeTransactionsMethod = SubscriptionServiceGrpc.getSubscribeTransactionsMethod) == null) {
          SubscriptionServiceGrpc.getSubscribeTransactionsMethod = getSubscribeTransactionsMethod =
              io.grpc.MethodDescriptor.<com.sui.rpc.v2.SubscriptionServiceProto.SubscribeTransactionsRequest, com.sui.rpc.v2.SubscriptionServiceProto.SubscribeTransactionsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SubscribeTransactions"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sui.rpc.v2.SubscriptionServiceProto.SubscribeTransactionsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sui.rpc.v2.SubscriptionServiceProto.SubscribeTransactionsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new SubscriptionServiceMethodDescriptorSupplier("SubscribeTransactions"))
              .build();
        }
      }
    }
    return getSubscribeTransactionsMethod;
  }

  private static volatile io.grpc.MethodDescriptor<com.sui.rpc.v2.SubscriptionServiceProto.SubscribeEventsRequest,
      com.sui.rpc.v2.SubscriptionServiceProto.SubscribeEventsResponse> getSubscribeEventsMethod;

  @io.grpc.stub.annotations.RpcMethod(
      fullMethodName = SERVICE_NAME + '/' + "SubscribeEvents",
      requestType = com.sui.rpc.v2.SubscriptionServiceProto.SubscribeEventsRequest.class,
      responseType = com.sui.rpc.v2.SubscriptionServiceProto.SubscribeEventsResponse.class,
      methodType = io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
  public static io.grpc.MethodDescriptor<com.sui.rpc.v2.SubscriptionServiceProto.SubscribeEventsRequest,
      com.sui.rpc.v2.SubscriptionServiceProto.SubscribeEventsResponse> getSubscribeEventsMethod() {
    io.grpc.MethodDescriptor<com.sui.rpc.v2.SubscriptionServiceProto.SubscribeEventsRequest, com.sui.rpc.v2.SubscriptionServiceProto.SubscribeEventsResponse> getSubscribeEventsMethod;
    if ((getSubscribeEventsMethod = SubscriptionServiceGrpc.getSubscribeEventsMethod) == null) {
      synchronized (SubscriptionServiceGrpc.class) {
        if ((getSubscribeEventsMethod = SubscriptionServiceGrpc.getSubscribeEventsMethod) == null) {
          SubscriptionServiceGrpc.getSubscribeEventsMethod = getSubscribeEventsMethod =
              io.grpc.MethodDescriptor.<com.sui.rpc.v2.SubscriptionServiceProto.SubscribeEventsRequest, com.sui.rpc.v2.SubscriptionServiceProto.SubscribeEventsResponse>newBuilder()
              .setType(io.grpc.MethodDescriptor.MethodType.SERVER_STREAMING)
              .setFullMethodName(generateFullMethodName(SERVICE_NAME, "SubscribeEvents"))
              .setSampledToLocalTracing(true)
              .setRequestMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sui.rpc.v2.SubscriptionServiceProto.SubscribeEventsRequest.getDefaultInstance()))
              .setResponseMarshaller(io.grpc.protobuf.ProtoUtils.marshaller(
                  com.sui.rpc.v2.SubscriptionServiceProto.SubscribeEventsResponse.getDefaultInstance()))
              .setSchemaDescriptor(new SubscriptionServiceMethodDescriptorSupplier("SubscribeEvents"))
              .build();
        }
      }
    }
    return getSubscribeEventsMethod;
  }

  /**
   * Creates a new async stub that supports all call types for the service
   */
  public static SubscriptionServiceStub newStub(io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<SubscriptionServiceStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<SubscriptionServiceStub>() {
        @java.lang.Override
        public SubscriptionServiceStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new SubscriptionServiceStub(channel, callOptions);
        }
      };
    return SubscriptionServiceStub.newStub(factory, channel);
  }

  /**
   * Creates a new blocking-style stub that supports unary and streaming output calls on the service
   */
  public static SubscriptionServiceBlockingStub newBlockingStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<SubscriptionServiceBlockingStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<SubscriptionServiceBlockingStub>() {
        @java.lang.Override
        public SubscriptionServiceBlockingStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new SubscriptionServiceBlockingStub(channel, callOptions);
        }
      };
    return SubscriptionServiceBlockingStub.newStub(factory, channel);
  }

  /**
   * Creates a new ListenableFuture-style stub that supports unary calls on the service
   */
  public static SubscriptionServiceFutureStub newFutureStub(
      io.grpc.Channel channel) {
    io.grpc.stub.AbstractStub.StubFactory<SubscriptionServiceFutureStub> factory =
      new io.grpc.stub.AbstractStub.StubFactory<SubscriptionServiceFutureStub>() {
        @java.lang.Override
        public SubscriptionServiceFutureStub newStub(io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
          return new SubscriptionServiceFutureStub(channel, callOptions);
        }
      };
    return SubscriptionServiceFutureStub.newStub(factory, channel);
  }

  /**
   * <pre>
   * SubscriptionService provides filtered, real-time streams of checkpoints,
   * transactions, and events.
   * Each Subscribe API pairs with the LedgerService List API of the same name:
   * requests take the same filter message, and responses carry the same item
   * and watermark shapes with identical cursor semantics.
   * Subscriptions do not support resumption. A new subscription always begins
   * at the current tip of the chain as seen by the server (the latest executed
   * checkpoint). To recover data missed between subscriptions, replay the gap
   * with the paired List API: pass the last received `Watermark.cursor` as
   * `options.after` on the List request (for checkpoints, pass the last
   * received `cursor + 1` as `start_checkpoint`). The List scan reads from the
   * indexed tip, which may trail the subscription's start position; repeat the
   * List call as the index advances until the replay reaches the position
   * established by the subscription's first frame.
   * A subscription behaves like an unbounded ascending scan: every frame
   * carries the subscriber's resume point, and progress advances as
   * checkpoints are fully covered. Two delivery guarantees keep sparse
   * filters live: the first frame on a filtered subscription is a
   * progress-only frame establishing the stream's start position, and
   * progress continues to advance with bounded staleness even when no item
   * matches.
   * Subscription streams have no successful end: they run until cancelled by
   * the client or terminated by the server with a gRPC status.
   * </pre>
   */
  public interface AsyncService {

    /**
     * <pre>
     * Subscribe to the stream of checkpoints.
     * The stream begins at the latest executed checkpoint as seen by the
     * server and yields checkpoints matching the filter as they are executed.
     * A checkpoint matches if any transaction it contains satisfies the
     * filter.
     * </pre>
     */
    default void subscribeCheckpoints(com.sui.rpc.v2.SubscriptionServiceProto.SubscribeCheckpointsRequest request,
        io.grpc.stub.StreamObserver<com.sui.rpc.v2.SubscriptionServiceProto.SubscribeCheckpointsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSubscribeCheckpointsMethod(), responseObserver);
    }

    /**
     * <pre>
     * Subscribe to the stream of transactions.
     * The stream begins at the latest executed checkpoint as seen by the
     * server and yields transactions matching the filter as they are executed.
     * </pre>
     */
    default void subscribeTransactions(com.sui.rpc.v2.SubscriptionServiceProto.SubscribeTransactionsRequest request,
        io.grpc.stub.StreamObserver<com.sui.rpc.v2.SubscriptionServiceProto.SubscribeTransactionsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSubscribeTransactionsMethod(), responseObserver);
    }

    /**
     * <pre>
     * Subscribe to the stream of events.
     * The stream begins at the latest executed checkpoint as seen by the
     * server and yields events matching the filter as they are emitted.
     * </pre>
     */
    default void subscribeEvents(com.sui.rpc.v2.SubscriptionServiceProto.SubscribeEventsRequest request,
        io.grpc.stub.StreamObserver<com.sui.rpc.v2.SubscriptionServiceProto.SubscribeEventsResponse> responseObserver) {
      io.grpc.stub.ServerCalls.asyncUnimplementedUnaryCall(getSubscribeEventsMethod(), responseObserver);
    }
  }

  /**
   * Base class for the server implementation of the service SubscriptionService.
   * <pre>
   * SubscriptionService provides filtered, real-time streams of checkpoints,
   * transactions, and events.
   * Each Subscribe API pairs with the LedgerService List API of the same name:
   * requests take the same filter message, and responses carry the same item
   * and watermark shapes with identical cursor semantics.
   * Subscriptions do not support resumption. A new subscription always begins
   * at the current tip of the chain as seen by the server (the latest executed
   * checkpoint). To recover data missed between subscriptions, replay the gap
   * with the paired List API: pass the last received `Watermark.cursor` as
   * `options.after` on the List request (for checkpoints, pass the last
   * received `cursor + 1` as `start_checkpoint`). The List scan reads from the
   * indexed tip, which may trail the subscription's start position; repeat the
   * List call as the index advances until the replay reaches the position
   * established by the subscription's first frame.
   * A subscription behaves like an unbounded ascending scan: every frame
   * carries the subscriber's resume point, and progress advances as
   * checkpoints are fully covered. Two delivery guarantees keep sparse
   * filters live: the first frame on a filtered subscription is a
   * progress-only frame establishing the stream's start position, and
   * progress continues to advance with bounded staleness even when no item
   * matches.
   * Subscription streams have no successful end: they run until cancelled by
   * the client or terminated by the server with a gRPC status.
   * </pre>
   */
  public static abstract class SubscriptionServiceImplBase
      implements io.grpc.BindableService, AsyncService {

    @java.lang.Override public final io.grpc.ServerServiceDefinition bindService() {
      return SubscriptionServiceGrpc.bindService(this);
    }
  }

  /**
   * A stub to allow clients to do asynchronous rpc calls to service SubscriptionService.
   * <pre>
   * SubscriptionService provides filtered, real-time streams of checkpoints,
   * transactions, and events.
   * Each Subscribe API pairs with the LedgerService List API of the same name:
   * requests take the same filter message, and responses carry the same item
   * and watermark shapes with identical cursor semantics.
   * Subscriptions do not support resumption. A new subscription always begins
   * at the current tip of the chain as seen by the server (the latest executed
   * checkpoint). To recover data missed between subscriptions, replay the gap
   * with the paired List API: pass the last received `Watermark.cursor` as
   * `options.after` on the List request (for checkpoints, pass the last
   * received `cursor + 1` as `start_checkpoint`). The List scan reads from the
   * indexed tip, which may trail the subscription's start position; repeat the
   * List call as the index advances until the replay reaches the position
   * established by the subscription's first frame.
   * A subscription behaves like an unbounded ascending scan: every frame
   * carries the subscriber's resume point, and progress advances as
   * checkpoints are fully covered. Two delivery guarantees keep sparse
   * filters live: the first frame on a filtered subscription is a
   * progress-only frame establishing the stream's start position, and
   * progress continues to advance with bounded staleness even when no item
   * matches.
   * Subscription streams have no successful end: they run until cancelled by
   * the client or terminated by the server with a gRPC status.
   * </pre>
   */
  public static final class SubscriptionServiceStub
      extends io.grpc.stub.AbstractAsyncStub<SubscriptionServiceStub> {
    private SubscriptionServiceStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected SubscriptionServiceStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new SubscriptionServiceStub(channel, callOptions);
    }

    /**
     * <pre>
     * Subscribe to the stream of checkpoints.
     * The stream begins at the latest executed checkpoint as seen by the
     * server and yields checkpoints matching the filter as they are executed.
     * A checkpoint matches if any transaction it contains satisfies the
     * filter.
     * </pre>
     */
    public void subscribeCheckpoints(com.sui.rpc.v2.SubscriptionServiceProto.SubscribeCheckpointsRequest request,
        io.grpc.stub.StreamObserver<com.sui.rpc.v2.SubscriptionServiceProto.SubscribeCheckpointsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getSubscribeCheckpointsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Subscribe to the stream of transactions.
     * The stream begins at the latest executed checkpoint as seen by the
     * server and yields transactions matching the filter as they are executed.
     * </pre>
     */
    public void subscribeTransactions(com.sui.rpc.v2.SubscriptionServiceProto.SubscribeTransactionsRequest request,
        io.grpc.stub.StreamObserver<com.sui.rpc.v2.SubscriptionServiceProto.SubscribeTransactionsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getSubscribeTransactionsMethod(), getCallOptions()), request, responseObserver);
    }

    /**
     * <pre>
     * Subscribe to the stream of events.
     * The stream begins at the latest executed checkpoint as seen by the
     * server and yields events matching the filter as they are emitted.
     * </pre>
     */
    public void subscribeEvents(com.sui.rpc.v2.SubscriptionServiceProto.SubscribeEventsRequest request,
        io.grpc.stub.StreamObserver<com.sui.rpc.v2.SubscriptionServiceProto.SubscribeEventsResponse> responseObserver) {
      io.grpc.stub.ClientCalls.asyncServerStreamingCall(
          getChannel().newCall(getSubscribeEventsMethod(), getCallOptions()), request, responseObserver);
    }
  }

  /**
   * A stub to allow clients to do synchronous rpc calls to service SubscriptionService.
   * <pre>
   * SubscriptionService provides filtered, real-time streams of checkpoints,
   * transactions, and events.
   * Each Subscribe API pairs with the LedgerService List API of the same name:
   * requests take the same filter message, and responses carry the same item
   * and watermark shapes with identical cursor semantics.
   * Subscriptions do not support resumption. A new subscription always begins
   * at the current tip of the chain as seen by the server (the latest executed
   * checkpoint). To recover data missed between subscriptions, replay the gap
   * with the paired List API: pass the last received `Watermark.cursor` as
   * `options.after` on the List request (for checkpoints, pass the last
   * received `cursor + 1` as `start_checkpoint`). The List scan reads from the
   * indexed tip, which may trail the subscription's start position; repeat the
   * List call as the index advances until the replay reaches the position
   * established by the subscription's first frame.
   * A subscription behaves like an unbounded ascending scan: every frame
   * carries the subscriber's resume point, and progress advances as
   * checkpoints are fully covered. Two delivery guarantees keep sparse
   * filters live: the first frame on a filtered subscription is a
   * progress-only frame establishing the stream's start position, and
   * progress continues to advance with bounded staleness even when no item
   * matches.
   * Subscription streams have no successful end: they run until cancelled by
   * the client or terminated by the server with a gRPC status.
   * </pre>
   */
  public static final class SubscriptionServiceBlockingStub
      extends io.grpc.stub.AbstractBlockingStub<SubscriptionServiceBlockingStub> {
    private SubscriptionServiceBlockingStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected SubscriptionServiceBlockingStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new SubscriptionServiceBlockingStub(channel, callOptions);
    }

    /**
     * <pre>
     * Subscribe to the stream of checkpoints.
     * The stream begins at the latest executed checkpoint as seen by the
     * server and yields checkpoints matching the filter as they are executed.
     * A checkpoint matches if any transaction it contains satisfies the
     * filter.
     * </pre>
     */
    public java.util.Iterator<com.sui.rpc.v2.SubscriptionServiceProto.SubscribeCheckpointsResponse> subscribeCheckpoints(
        com.sui.rpc.v2.SubscriptionServiceProto.SubscribeCheckpointsRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getSubscribeCheckpointsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Subscribe to the stream of transactions.
     * The stream begins at the latest executed checkpoint as seen by the
     * server and yields transactions matching the filter as they are executed.
     * </pre>
     */
    public java.util.Iterator<com.sui.rpc.v2.SubscriptionServiceProto.SubscribeTransactionsResponse> subscribeTransactions(
        com.sui.rpc.v2.SubscriptionServiceProto.SubscribeTransactionsRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getSubscribeTransactionsMethod(), getCallOptions(), request);
    }

    /**
     * <pre>
     * Subscribe to the stream of events.
     * The stream begins at the latest executed checkpoint as seen by the
     * server and yields events matching the filter as they are emitted.
     * </pre>
     */
    public java.util.Iterator<com.sui.rpc.v2.SubscriptionServiceProto.SubscribeEventsResponse> subscribeEvents(
        com.sui.rpc.v2.SubscriptionServiceProto.SubscribeEventsRequest request) {
      return io.grpc.stub.ClientCalls.blockingServerStreamingCall(
          getChannel(), getSubscribeEventsMethod(), getCallOptions(), request);
    }
  }

  /**
   * A stub to allow clients to do ListenableFuture-style rpc calls to service SubscriptionService.
   * <pre>
   * SubscriptionService provides filtered, real-time streams of checkpoints,
   * transactions, and events.
   * Each Subscribe API pairs with the LedgerService List API of the same name:
   * requests take the same filter message, and responses carry the same item
   * and watermark shapes with identical cursor semantics.
   * Subscriptions do not support resumption. A new subscription always begins
   * at the current tip of the chain as seen by the server (the latest executed
   * checkpoint). To recover data missed between subscriptions, replay the gap
   * with the paired List API: pass the last received `Watermark.cursor` as
   * `options.after` on the List request (for checkpoints, pass the last
   * received `cursor + 1` as `start_checkpoint`). The List scan reads from the
   * indexed tip, which may trail the subscription's start position; repeat the
   * List call as the index advances until the replay reaches the position
   * established by the subscription's first frame.
   * A subscription behaves like an unbounded ascending scan: every frame
   * carries the subscriber's resume point, and progress advances as
   * checkpoints are fully covered. Two delivery guarantees keep sparse
   * filters live: the first frame on a filtered subscription is a
   * progress-only frame establishing the stream's start position, and
   * progress continues to advance with bounded staleness even when no item
   * matches.
   * Subscription streams have no successful end: they run until cancelled by
   * the client or terminated by the server with a gRPC status.
   * </pre>
   */
  public static final class SubscriptionServiceFutureStub
      extends io.grpc.stub.AbstractFutureStub<SubscriptionServiceFutureStub> {
    private SubscriptionServiceFutureStub(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      super(channel, callOptions);
    }

    @java.lang.Override
    protected SubscriptionServiceFutureStub build(
        io.grpc.Channel channel, io.grpc.CallOptions callOptions) {
      return new SubscriptionServiceFutureStub(channel, callOptions);
    }
  }

  private static final int METHODID_SUBSCRIBE_CHECKPOINTS = 0;
  private static final int METHODID_SUBSCRIBE_TRANSACTIONS = 1;
  private static final int METHODID_SUBSCRIBE_EVENTS = 2;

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
        case METHODID_SUBSCRIBE_CHECKPOINTS:
          serviceImpl.subscribeCheckpoints((com.sui.rpc.v2.SubscriptionServiceProto.SubscribeCheckpointsRequest) request,
              (io.grpc.stub.StreamObserver<com.sui.rpc.v2.SubscriptionServiceProto.SubscribeCheckpointsResponse>) responseObserver);
          break;
        case METHODID_SUBSCRIBE_TRANSACTIONS:
          serviceImpl.subscribeTransactions((com.sui.rpc.v2.SubscriptionServiceProto.SubscribeTransactionsRequest) request,
              (io.grpc.stub.StreamObserver<com.sui.rpc.v2.SubscriptionServiceProto.SubscribeTransactionsResponse>) responseObserver);
          break;
        case METHODID_SUBSCRIBE_EVENTS:
          serviceImpl.subscribeEvents((com.sui.rpc.v2.SubscriptionServiceProto.SubscribeEventsRequest) request,
              (io.grpc.stub.StreamObserver<com.sui.rpc.v2.SubscriptionServiceProto.SubscribeEventsResponse>) responseObserver);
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
          getSubscribeCheckpointsMethod(),
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
            new MethodHandlers<
              com.sui.rpc.v2.SubscriptionServiceProto.SubscribeCheckpointsRequest,
              com.sui.rpc.v2.SubscriptionServiceProto.SubscribeCheckpointsResponse>(
                service, METHODID_SUBSCRIBE_CHECKPOINTS)))
        .addMethod(
          getSubscribeTransactionsMethod(),
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
            new MethodHandlers<
              com.sui.rpc.v2.SubscriptionServiceProto.SubscribeTransactionsRequest,
              com.sui.rpc.v2.SubscriptionServiceProto.SubscribeTransactionsResponse>(
                service, METHODID_SUBSCRIBE_TRANSACTIONS)))
        .addMethod(
          getSubscribeEventsMethod(),
          io.grpc.stub.ServerCalls.asyncServerStreamingCall(
            new MethodHandlers<
              com.sui.rpc.v2.SubscriptionServiceProto.SubscribeEventsRequest,
              com.sui.rpc.v2.SubscriptionServiceProto.SubscribeEventsResponse>(
                service, METHODID_SUBSCRIBE_EVENTS)))
        .build();
  }

  private static abstract class SubscriptionServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoFileDescriptorSupplier, io.grpc.protobuf.ProtoServiceDescriptorSupplier {
    SubscriptionServiceBaseDescriptorSupplier() {}

    @java.lang.Override
    public com.google.protobuf.Descriptors.FileDescriptor getFileDescriptor() {
      return com.sui.rpc.v2.SubscriptionServiceProto.getDescriptor();
    }

    @java.lang.Override
    public com.google.protobuf.Descriptors.ServiceDescriptor getServiceDescriptor() {
      return getFileDescriptor().findServiceByName("SubscriptionService");
    }
  }

  private static final class SubscriptionServiceFileDescriptorSupplier
      extends SubscriptionServiceBaseDescriptorSupplier {
    SubscriptionServiceFileDescriptorSupplier() {}
  }

  private static final class SubscriptionServiceMethodDescriptorSupplier
      extends SubscriptionServiceBaseDescriptorSupplier
      implements io.grpc.protobuf.ProtoMethodDescriptorSupplier {
    private final String methodName;

    SubscriptionServiceMethodDescriptorSupplier(String methodName) {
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
      synchronized (SubscriptionServiceGrpc.class) {
        result = serviceDescriptor;
        if (result == null) {
          serviceDescriptor = result = io.grpc.ServiceDescriptor.newBuilder(SERVICE_NAME)
              .setSchemaDescriptor(new SubscriptionServiceFileDescriptorSupplier())
              .addMethod(getSubscribeCheckpointsMethod())
              .addMethod(getSubscribeTransactionsMethod())
              .addMethod(getSubscribeEventsMethod())
              .build();
        }
      }
    }
    return result;
  }
}
