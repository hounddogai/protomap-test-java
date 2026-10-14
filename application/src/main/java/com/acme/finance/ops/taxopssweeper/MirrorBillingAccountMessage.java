package com.acme.finance.ops.taxopssweeper;

import com.acme.billing.v1.BillingAccountServiceGrpc;
import com.acme.billing.v1.UpdateBillingAccountRequest;
import com.acme.edgegateway.v1.RouteBindingQueryServiceGrpc;
import com.acme.edgegateway.v1.SummarizeRouteBindingsRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.secrets.v1.ListSecretsRequest;
import com.acme.secrets.v1.SecretServiceGrpc;
import com.acme.treasury.v1.AdvanceCashPositionWorkflowRequest;
import com.acme.treasury.v1.CashPositionWorkflowServiceGrpc;
import java.util.Map;

/** Reads acme.billing.v1.BillingAccountService/UpdateBillingAccount and hands what it keeps to the sink of its kind. */
final class MirrorBillingAccountMessage {
    private MirrorBillingAccountMessage() {}

    /** What the job keeps of each UpdateBillingAccount response. */
    record Snapshot(String message, String billingAccountId, String currencyCode) {}

    /** Where the job hands each item. */
    interface Sink {
        void write(Snapshot item);
    }

    /** Passes items to acme.edgegateway.v1.RouteBindingQueryService. */
    static final class RouteBindingQuerySink implements Sink {
        private final RouteBindingQueryServiceGrpc.RouteBindingQueryServiceBlockingStub stub;

        RouteBindingQuerySink(ChannelRegistry channels) {
            this.stub = RouteBindingQueryServiceGrpc.newBlockingStub(channels.lookup("acme.edgegateway.v1.RouteBindingQueryService"));
        }

        @Override
        public void write(Snapshot item) {
            stub.summarizeRouteBindings(SummarizeRouteBindingsRequest.newBuilder()
                    .setReason(item.currencyCode())
                    .build());
        }
    }

    /** Hands items to acme.secrets.v1.SecretService. */
    static final class SecretSink implements Sink {
        private final SecretServiceGrpc.SecretServiceBlockingStub stub;

        SecretSink(ChannelRegistry channels) {
            this.stub = SecretServiceGrpc.newBlockingStub(channels.lookup("acme.secrets.v1.SecretService"));
        }

        @Override
        public void write(Snapshot item) {
            stub.listSecrets(ListSecretsRequest.newBuilder()
                    .setFilter(ListSecretsRequest.Filter.newBuilder().setRegion(item.message()))
                    .build());
        }
    }

    /** Writes items to acme.treasury.v1.CashPositionWorkflowService. */
    static final class CashPositionWorkflowSink implements Sink {
        private final CashPositionWorkflowServiceGrpc.CashPositionWorkflowServiceBlockingStub stub;

        CashPositionWorkflowSink(ChannelRegistry channels) {
            this.stub = CashPositionWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.CashPositionWorkflowService"));
        }

        @Override
        public void write(Snapshot item) {
            stub.advanceCashPositionWorkflow(AdvanceCashPositionWorkflowRequest.newBuilder()
                    .setDetails(AdvanceCashPositionWorkflowRequest.Details.newBuilder().setInitiatedBy(item.message()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = BillingAccountServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.BillingAccountService"));
        var found = reader.updateBillingAccount(UpdateBillingAccountRequest.newBuilder().build());
        Snapshot item = new Snapshot(
                found.getResult().getMessage(),
                found.getBillingAccount().getBillingAccountId(),
                found.getBillingAccount().getCurrencyCode());
        routeMirrorBillingAccountMessage("secret", item, Map.of(
                "route-binding-query", new RouteBindingQuerySink(channels),
                "secret", new SecretSink(channels),
                "cash-position-workflow", new CashPositionWorkflowSink(channels)));
    }

    /** Hands an item to the sink registered for its kind. */
    static void routeMirrorBillingAccountMessage(String kind, Snapshot item, Map<String, Sink> registry) {
        Sink sink = registry.get(kind);
        if (sink == null) {
            throw new IllegalStateException("nothing registered for " + kind);
        }
        sink.write(item);
    }
}
