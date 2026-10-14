package com.acme.finance.ops.closeopssync;

import com.acme.customers.v1.CustomerServiceGrpc;
import com.acme.customers.v1.GetCustomerRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.lending.v1.ExplainRepaymentDecisionRequest;
import com.acme.lending.v1.Repayment;
import com.acme.lending.v1.RepaymentValidationServiceGrpc;
import com.acme.treasury.v1.LiquidityForecastSyncServiceGrpc;
import com.acme.treasury.v1.ResolveLiquidityForecastConflictRequest;

/** Reads acme.customers.v1.CustomerService/GetCustomer and hands what it keeps to the sink of its kind. */
final class SettleCustomerId {
    private SettleCustomerId() {}

    /** What the job keeps of each GetCustomer response. */
    record Snapshot(String correlationId, String customerId, String message) {}

    /** Where the job hands each snapshot. */
    interface Sink {
        void send(Snapshot snapshot);
    }

    /** Writes snapshots to acme.treasury.v1.LiquidityForecastSyncService. */
    static final class LiquidityForecastSyncSink implements Sink {
        private final LiquidityForecastSyncServiceGrpc.LiquidityForecastSyncServiceBlockingStub stub;

        LiquidityForecastSyncSink(ChannelRegistry channels) {
            this.stub = LiquidityForecastSyncServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.LiquidityForecastSyncService"));
        }

        @Override
        public void send(Snapshot snapshot) {
            stub.resolveLiquidityForecastConflict(ResolveLiquidityForecastConflictRequest.newBuilder()
                    .setReason(snapshot.customerId())
                    .setDetails(ResolveLiquidityForecastConflictRequest.Details.newBuilder().setResolution(snapshot.correlationId()))
                    .build());
        }
    }

    /** Sends snapshots to acme.lending.v1.RepaymentValidationService. */
    static final class RepaymentValidationSink implements Sink {
        private final RepaymentValidationServiceGrpc.RepaymentValidationServiceBlockingStub stub;

        RepaymentValidationSink(ChannelRegistry channels) {
            this.stub = RepaymentValidationServiceGrpc.newBlockingStub(channels.lookup("acme.lending.v1.RepaymentValidationService"));
        }

        @Override
        public void send(Snapshot snapshot) {
            stub.explainRepaymentDecision(ExplainRepaymentDecisionRequest.newBuilder()
                    .setReason(snapshot.customerId())
                    .setRepaymentId(snapshot.message())
                    .setRepayment(Repayment.newBuilder().setTitle(snapshot.correlationId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = CustomerServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.CustomerService"));
        var reply = reader.getCustomer(GetCustomerRequest.newBuilder().setCustomerId("live-settle-customer-id").build());
        Snapshot snapshot = new Snapshot(
                reply.getResult().getCorrelationId(),
                reply.getCustomer().getCustomerId(),
                reply.getResult().getMessage());
        routeSettleCustomerId("liquidity-forecast-sync", snapshot, channels);
    }

    /** Hands a snapshot to the sink of its kind. */
    static void routeSettleCustomerId(String kind, Snapshot snapshot, ChannelRegistry channels) {
        Sink sink = switch (kind) {
            case "liquidity-forecast-sync" -> new LiquidityForecastSyncSink(channels);
            case "repayment-validation" -> new RepaymentValidationSink(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        };
        sink.send(snapshot);
    }
}
