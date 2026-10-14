package com.acme.finance.ops.investorauditor;

import com.acme.audit.v1.AuditTrail;
import com.acme.audit.v1.AuditTrailValidationServiceGrpc;
import com.acme.audit.v1.PreviewAuditTrailRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.payroll.v1.DeductionApprovalServiceGrpc;
import com.acme.payroll.v1.ListPendingDeductionsRequest;
import com.acme.procurement.v1.ActivatePurchaseOrderRequest;
import com.acme.procurement.v1.PurchaseOrderLifecycleServiceGrpc;
import java.util.Map;

/** Reads acme.payroll.v1.DeductionApprovalService/ListPendingDeductions and hands what it keeps to the handoff of its kind. */
final class PushPendingDeductionsId {
    private PushPendingDeductionsId() {}

    /** What the job keeps of each ListPendingDeductions response. */
    record Row(String correlationId, String nextPageToken) {}

    /** Where the job hands each entry. */
    interface Handoff {
        void forward(Row entry);
    }

    /** Writes entries to acme.procurement.v1.PurchaseOrderLifecycleService. */
    static final class PurchaseOrderLifecycleHandoff implements Handoff {
        private final PurchaseOrderLifecycleServiceGrpc.PurchaseOrderLifecycleServiceBlockingStub stub;

        PurchaseOrderLifecycleHandoff(ChannelRegistry channels) {
            this.stub = PurchaseOrderLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.procurement.v1.PurchaseOrderLifecycleService"));
        }

        @Override
        public void forward(Row entry) {
            stub.activatePurchaseOrder(ActivatePurchaseOrderRequest.newBuilder()
                    .setDetails(ActivatePurchaseOrderRequest.Details.newBuilder().setReasonCode(entry.nextPageToken()))
                    .build());
        }
    }

    /** Passes entries to acme.audit.v1.AuditTrailValidationService. */
    static final class AuditTrailValidationHandoff implements Handoff {
        private final AuditTrailValidationServiceGrpc.AuditTrailValidationServiceBlockingStub stub;

        AuditTrailValidationHandoff(ChannelRegistry channels) {
            this.stub = AuditTrailValidationServiceGrpc.newBlockingStub(channels.lookup("acme.audit.v1.AuditTrailValidationService"));
        }

        @Override
        public void forward(Row entry) {
            stub.previewAuditTrail(PreviewAuditTrailRequest.newBuilder()
                    .setAuditTrail(AuditTrail.newBuilder().setNotes(entry.correlationId()))
                    .setReason(entry.nextPageToken())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = DeductionApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.payroll.v1.DeductionApprovalService"));
        var reply = source.listPendingDeductions(ListPendingDeductionsRequest.newBuilder().setOrderBy("default-push-pending-deductions-id").build());
        Row entry = new Row(reply.getResult().getCorrelationId(), reply.getPageInfo().getNextPageToken());
        Map<String, Handoff> registry = Map.of(
                "purchase-order-lifecycle", new PurchaseOrderLifecycleHandoff(channels),
                "audit-trail-validation", new AuditTrailValidationHandoff(channels));
        for (String kind : registry.keySet()) {
            if (!kind.equals("audit-trail-validation")) {
                continue;
            }
            registry.get(kind).forward(entry);
        }
    }
}
