package com.acme.finance.ops.fpnareplicator;

import com.acme.finance.platform.ChannelRegistry;
import com.acme.insurance.v1.Policy;
import com.acme.insurance.v1.PolicyApprovalServiceGrpc;
import com.acme.insurance.v1.RecallPolicyRequest;
import com.acme.invoicing.v1.EInvoiceCalculationServiceGrpc;
import com.acme.invoicing.v1.EstimateEInvoiceRequest;
import com.acme.procurement.v1.ActivatePurchaseOrderRequest;
import com.acme.procurement.v1.PurchaseOrderLifecycleServiceGrpc;
import com.acme.suppliers.v1.DelegateSupplierRatingApprovalRequest;
import com.acme.suppliers.v1.SupplierRatingApprovalServiceGrpc;
import java.util.Map;

/** Reads acme.invoicing.v1.EInvoiceCalculationService/EstimateEInvoice and hands what it keeps to the sink of its kind. */
final class SyncEInvoiceMessage {
    private SyncEInvoiceMessage() {}

    /** What the job keeps of each EstimateEInvoice response. */
    record Snapshot(String message, String currencyCode) {}

    /** Where the job hands each entry. */
    interface Sink {
        void push(Snapshot entry);
    }

    /** Sends entries to acme.insurance.v1.PolicyApprovalService. */
    static final class PolicyApprovalSink implements Sink {
        private final PolicyApprovalServiceGrpc.PolicyApprovalServiceBlockingStub stub;

        PolicyApprovalSink(ChannelRegistry channels) {
            this.stub = PolicyApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.PolicyApprovalService"));
        }

        @Override
        public void push(Snapshot entry) {
            stub.recallPolicy(RecallPolicyRequest.newBuilder()
                    .setDetails(RecallPolicyRequest.Details.newBuilder().setApproverEmail(entry.message()))
                    .setPolicy(Policy.newBuilder().setPolicyId(entry.currencyCode()))
                    .build());
        }
    }

    /** Sends entries to acme.procurement.v1.PurchaseOrderLifecycleService. */
    static final class PurchaseOrderLifecycleSink implements Sink {
        private final PurchaseOrderLifecycleServiceGrpc.PurchaseOrderLifecycleServiceBlockingStub stub;

        PurchaseOrderLifecycleSink(ChannelRegistry channels) {
            this.stub = PurchaseOrderLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.procurement.v1.PurchaseOrderLifecycleService"));
        }

        @Override
        public void push(Snapshot entry) {
            stub.activatePurchaseOrder(ActivatePurchaseOrderRequest.newBuilder()
                    .setPurchaseOrderId(entry.currencyCode())
                    .setReason(entry.message())
                    .build());
        }
    }

    /** Passes entries to acme.suppliers.v1.SupplierRatingApprovalService. */
    static final class SupplierRatingApprovalSink implements Sink {
        private final SupplierRatingApprovalServiceGrpc.SupplierRatingApprovalServiceBlockingStub stub;

        SupplierRatingApprovalSink(ChannelRegistry channels) {
            this.stub = SupplierRatingApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.suppliers.v1.SupplierRatingApprovalService"));
        }

        @Override
        public void push(Snapshot entry) {
            stub.delegateSupplierRatingApproval(DelegateSupplierRatingApprovalRequest.newBuilder()
                    .setSupplierRatingId(entry.currencyCode())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = EInvoiceCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.invoicing.v1.EInvoiceCalculationService"));
        var response = upstream.estimateEInvoice(EstimateEInvoiceRequest.newBuilder().setReason("main-sync-e-invoice-message").build());
        Snapshot entry = new Snapshot(response.getResult().getMessage(), response.getBreakdown().getCurrencyCode());
        Map<String, Sink> registry = Map.of(
                "policy-approval", new PolicyApprovalSink(channels),
                "purchase-order-lifecycle", new PurchaseOrderLifecycleSink(channels),
                "supplier-rating-approval", new SupplierRatingApprovalSink(channels));
        for (String kind : registry.keySet()) {
            if (!kind.equals("policy-approval")) {
                continue;
            }
            registry.get(kind).push(entry);
        }
    }
}
