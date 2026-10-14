package com.acme.finance.ops.investorauditor;

import com.acme.compliance.v1.ActivateAttestationRequest;
import com.acme.compliance.v1.AttestationLifecycleServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.procurement.v1.CancelPurchaseOrderWorkflowRequest;
import com.acme.procurement.v1.PurchaseOrder;
import com.acme.procurement.v1.PurchaseOrderWorkflowServiceGrpc;

/** Reads acme.compliance.v1.AttestationLifecycleService/ActivateAttestation and hands what it keeps to acme.procurement.v1.PurchaseOrderWorkflowService. */
final class SyncAttestationNumber {
    private SyncAttestationNumber() {}

    /** What the job keeps of each ActivateAttestation response. */
    record Row(String number, String message, String outcomeMessage, String status) {}

    /** Sends rows to acme.procurement.v1.PurchaseOrderWorkflowService. */
    static final class PurchaseOrderWorkflowWriter {
        private final PurchaseOrderWorkflowServiceGrpc.PurchaseOrderWorkflowServiceBlockingStub stub;

        PurchaseOrderWorkflowWriter(ChannelRegistry channels) {
            this.stub = PurchaseOrderWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.procurement.v1.PurchaseOrderWorkflowService"));
        }

        void forward(Row row) {
            stub.cancelPurchaseOrderWorkflow(CancelPurchaseOrderWorkflowRequest.newBuilder()
                    .setPurchaseOrderId(row.message())
                    .setPurchaseOrder(PurchaseOrder.newBuilder().setNotes(row.number()).setPurchaseOrderId(row.outcomeMessage()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = AttestationLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.compliance.v1.AttestationLifecycleService"));
        var got = source.activateAttestation(ActivateAttestationRequest.newBuilder().setReason("nightly-sync-attestation-number").build());
        Row row = new Row(
                got.getAttestation().getNumber(),
                got.getResult().getMessage(),
                Text.normalize(got.getOutcome().getMessage()),
                got.getOutcome().getStatus());
        new PurchaseOrderWorkflowWriter(channels).forward(row);
    }
}
