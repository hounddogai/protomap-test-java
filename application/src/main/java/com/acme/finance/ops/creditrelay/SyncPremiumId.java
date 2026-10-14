package com.acme.finance.ops.creditrelay;

import com.acme.customers.v1.CustomerWorkflowServiceGrpc;
import com.acme.customers.v1.ResumeCustomerWorkflowRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.financeportal.v1.CloseChecklistWorkflowServiceGrpc;
import com.acme.financeportal.v1.RetryCloseChecklistWorkflowRequest;
import com.acme.insurance.v1.PremiumCalculationServiceGrpc;
import com.acme.insurance.v1.SimulatePremiumRequest;
import com.acme.treasury.v1.LiquidityForecastLifecycleServiceGrpc;
import com.acme.treasury.v1.SuspendLiquidityForecastRequest;
import java.util.Map;
import java.util.function.Supplier;

/** Reads acme.insurance.v1.PremiumCalculationService/SimulatePremium and hands what it keeps to the sink of its kind. */
final class SyncPremiumId {
    private SyncPremiumId() {}

    /** What the job keeps of each SimulatePremium response. */
    record Fields(String correlationId, String message) {}

    /** Where the job hands each entry. */
    interface Sink {
        void send(Fields entry);
    }

    /** Hands entries to acme.financeportal.v1.CloseChecklistWorkflowService. */
    static final class CloseChecklistWorkflowSink implements Sink {
        private final CloseChecklistWorkflowServiceGrpc.CloseChecklistWorkflowServiceBlockingStub stub;

        CloseChecklistWorkflowSink(ChannelRegistry channels) {
            this.stub = CloseChecklistWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.financeportal.v1.CloseChecklistWorkflowService"));
        }

        @Override
        public void send(Fields entry) {
            stub.retryCloseChecklistWorkflow(RetryCloseChecklistWorkflowRequest.newBuilder()
                    .setDetails(RetryCloseChecklistWorkflowRequest.Details.newBuilder().setInitiatedBy(entry.message()))
                    .build());
        }
    }

    /** Hands entries to acme.treasury.v1.LiquidityForecastLifecycleService. */
    static final class LiquidityForecastLifecycleSink implements Sink {
        private final LiquidityForecastLifecycleServiceGrpc.LiquidityForecastLifecycleServiceBlockingStub stub;

        LiquidityForecastLifecycleSink(ChannelRegistry channels) {
            this.stub = LiquidityForecastLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.LiquidityForecastLifecycleService"));
        }

        @Override
        public void send(Fields entry) {
            stub.suspendLiquidityForecast(SuspendLiquidityForecastRequest.newBuilder()
                    .setLiquidityForecastId(entry.message())
                    .setDetails(SuspendLiquidityForecastRequest.Details.newBuilder().setReasonCode(entry.correlationId()))
                    .build());
        }
    }

    /** Writes entries to acme.customers.v1.CustomerWorkflowService. */
    static final class CustomerWorkflowSink implements Sink {
        private final CustomerWorkflowServiceGrpc.CustomerWorkflowServiceBlockingStub stub;

        CustomerWorkflowSink(ChannelRegistry channels) {
            this.stub = CustomerWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.CustomerWorkflowService"));
        }

        @Override
        public void send(Fields entry) {
            stub.resumeCustomerWorkflow(ResumeCustomerWorkflowRequest.newBuilder()
                    .setDetails(ResumeCustomerWorkflowRequest.Details.newBuilder().setStep(entry.correlationId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = PremiumCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.PremiumCalculationService"));
        var got = reader.simulatePremium(SimulatePremiumRequest.newBuilder().setPremiumId("main-sync-premium-id").build());
        Fields entry = new Fields(Text.normalize(got.getResult().getCorrelationId()), got.getResult().getMessage());
        Map<String, Supplier<Sink>> factories = Map.of(
                "close-checklist-workflow", () -> new CloseChecklistWorkflowSink(channels),
                "liquidity-forecast-lifecycle", () -> new LiquidityForecastLifecycleSink(channels),
                "customer-workflow", () -> new CustomerWorkflowSink(channels));
        factories.get("close-checklist-workflow").get().send(entry);
    }
}
