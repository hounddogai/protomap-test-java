package com.acme.finance.ops.investorauditor;

import com.acme.analytics.v1.AnalyticsEventQueryServiceGrpc;
import com.acme.analytics.v1.SuggestAnalyticsEventsRequest;
import com.acme.expenses.v1.InspectReceiptWorkflowRequest;
import com.acme.expenses.v1.ReceiptWorkflowServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.insurance.v1.ActivatePolicyRequest;
import com.acme.insurance.v1.PolicyLifecycleServiceGrpc;
import java.util.Map;

/** Reads acme.insurance.v1.PolicyLifecycleService/ActivatePolicy and hands what it keeps to the handoff of its kind. */
final class ExportPolicyMessage {
    private ExportPolicyMessage() {}

    /** What the job keeps of each ActivatePolicy response. */
    record Snapshot(String message, String resultMessage, String currencyCode, String policyId) {}

    /** Where the job hands each entry. */
    interface Handoff {
        void send(Snapshot entry);
    }

    /** Sends entries to acme.expenses.v1.ReceiptWorkflowService. */
    static final class ReceiptWorkflowHandoff implements Handoff {
        private final ReceiptWorkflowServiceGrpc.ReceiptWorkflowServiceBlockingStub stub;

        ReceiptWorkflowHandoff(ChannelRegistry channels) {
            this.stub = ReceiptWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.ReceiptWorkflowService"));
        }

        @Override
        public void send(Snapshot entry) {
            stub.inspectReceiptWorkflow(InspectReceiptWorkflowRequest.newBuilder()
                    .setReceiptId(entry.currencyCode())
                    .build());
        }
    }

    /** Sends entries to acme.analytics.v1.AnalyticsEventQueryService. */
    static final class AnalyticsEventQueryHandoff implements Handoff {
        private final AnalyticsEventQueryServiceGrpc.AnalyticsEventQueryServiceBlockingStub stub;

        AnalyticsEventQueryHandoff(ChannelRegistry channels) {
            this.stub = AnalyticsEventQueryServiceGrpc.newBlockingStub(channels.lookup("acme.analytics.v1.AnalyticsEventQueryService"));
        }

        @Override
        public void send(Snapshot entry) {
            stub.suggestAnalyticsEvents(SuggestAnalyticsEventsRequest.newBuilder()
                    .setFilter(SuggestAnalyticsEventsRequest.Filter.newBuilder().setRegion(entry.policyId()).setQuery(entry.message()).setOwnerId(entry.currencyCode()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = PolicyLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.PolicyLifecycleService"));
        var reply = reader.activatePolicy(ActivatePolicyRequest.newBuilder().setReason("nightly-export-policy-message").build());
        Snapshot entry = new Snapshot(
                reply.getOutcome().getMessage(),
                reply.getResult().getMessage(),
                Text.normalize(reply.getPolicy().getCurrencyCode()),
                reply.getPolicy().getPolicyId());
        routeExportPolicyMessage("analytics-event-query", entry, Map.of(
                "receipt-workflow", new ReceiptWorkflowHandoff(channels),
                "analytics-event-query", new AnalyticsEventQueryHandoff(channels)));
    }

    /** Hands an entry to the handoff registered for its kind. */
    static void routeExportPolicyMessage(String kind, Snapshot entry, Map<String, Handoff> registry) {
        Handoff handoff = registry.get(kind);
        if (handoff == null) {
            throw new IllegalStateException("nothing registered for " + kind);
        }
        handoff.send(entry);
    }
}
