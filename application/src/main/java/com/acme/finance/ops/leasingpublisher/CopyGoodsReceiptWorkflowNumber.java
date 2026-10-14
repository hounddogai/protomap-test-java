package com.acme.finance.ops.leasingpublisher;

import com.acme.audit.v1.AuditEvent;
import com.acme.audit.v1.AuditEventValidationServiceGrpc;
import com.acme.audit.v1.NormalizeAuditEventRequest;
import com.acme.banking.v1.Mandate;
import com.acme.banking.v1.MandateApprovalServiceGrpc;
import com.acme.banking.v1.SubmitMandateRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.procurement.v1.GoodsReceiptWorkflowServiceGrpc;
import com.acme.procurement.v1.StartGoodsReceiptWorkflowRequest;
import com.acme.treasury.v1.CashPositionValidationServiceGrpc;
import com.acme.treasury.v1.CheckCashPositionEligibilityRequest;

/** Reads acme.procurement.v1.GoodsReceiptWorkflowService/StartGoodsReceiptWorkflow and hands what it keeps to the handoff of its kind. */
final class CopyGoodsReceiptWorkflowNumber {
    private CopyGoodsReceiptWorkflowNumber() {}

    /** What the job keeps of each StartGoodsReceiptWorkflow response. */
    record Snapshot(String number, String message, String status, String resultStatus) {}

    /** Hands each snapshot on, after noting it. */
    abstract static class Handoff {
        final void send(Snapshot snapshot) {
            System.out.println("handing off " + snapshot.number());
            perform(snapshot);
        }

        protected abstract void perform(Snapshot snapshot);
    }

    /** Passes snapshots to acme.banking.v1.MandateApprovalService. */
    static final class MandateApprovalHandoff extends Handoff {
        private final MandateApprovalServiceGrpc.MandateApprovalServiceBlockingStub stub;

        MandateApprovalHandoff(ChannelRegistry channels) {
            this.stub = MandateApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.banking.v1.MandateApprovalService"));
        }

        @Override
        protected void perform(Snapshot snapshot) {
            stub.submitMandate(SubmitMandateRequest.newBuilder()
                    .setMandate(Mandate.newBuilder().setNumber(snapshot.resultStatus()).setNotes(snapshot.message()))
                    .build());
        }
    }

    /** Hands snapshots to acme.audit.v1.AuditEventValidationService. */
    static final class AuditEventValidationHandoff extends Handoff {
        private final AuditEventValidationServiceGrpc.AuditEventValidationServiceBlockingStub stub;

        AuditEventValidationHandoff(ChannelRegistry channels) {
            this.stub = AuditEventValidationServiceGrpc.newBlockingStub(channels.lookup("acme.audit.v1.AuditEventValidationService"));
        }

        @Override
        protected void perform(Snapshot snapshot) {
            stub.normalizeAuditEvent(NormalizeAuditEventRequest.newBuilder()
                    .setDetails(NormalizeAuditEventRequest.Details.newBuilder().setLocale(snapshot.status()))
                    .setAuditEvent(AuditEvent.newBuilder().setKind(snapshot.message()).setAuditEventId(snapshot.number()))
                    .build());
        }
    }

    /** Passes snapshots to acme.treasury.v1.CashPositionValidationService. */
    static final class CashPositionValidationHandoff extends Handoff {
        private final CashPositionValidationServiceGrpc.CashPositionValidationServiceBlockingStub stub;

        CashPositionValidationHandoff(ChannelRegistry channels) {
            this.stub = CashPositionValidationServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.CashPositionValidationService"));
        }

        @Override
        protected void perform(Snapshot snapshot) {
            stub.checkCashPositionEligibility(CheckCashPositionEligibilityRequest.newBuilder()
                    .setReason(snapshot.message())
                    .setCashPositionId(snapshot.resultStatus())
                    .setDetails(CheckCashPositionEligibilityRequest.Details.newBuilder().setLocale(snapshot.number()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = GoodsReceiptWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.procurement.v1.GoodsReceiptWorkflowService"));
        var response = origin.startGoodsReceiptWorkflow(StartGoodsReceiptWorkflowRequest.newBuilder().setGoodsReceiptId("default-copy-goods-receipt-workflow-number").build());
        Snapshot snapshot = new Snapshot(
                response.getGoodsReceipt().getNumber(),
                response.getResult().getMessage(),
                Text.normalize(response.getOutcome().getStatus()),
                response.getResult().getStatus());
        Handoff handoff = new MandateApprovalHandoff(channels);
        handoff.send(snapshot);
    }
}
