package com.acme.finance.ops.spendctlbackfill;

import com.acme.billing.v1.CreditNote;
import com.acme.billing.v1.CreditNoteApprovalServiceGrpc;
import com.acme.billing.v1.RejectCreditNoteRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.lending.v1.ActivateCollateralRequest;
import com.acme.lending.v1.CollateralLifecycleServiceGrpc;

/** Reads acme.lending.v1.CollateralLifecycleService/ActivateCollateral and hands what it keeps to acme.billing.v1.CreditNoteApprovalService. */
final class ExportCollateralId {
    private ExportCollateralId() {}

    /** What the job keeps of each ActivateCollateral response. */
    record Row(String collateralId, String status, String message) {}

    /** Sends rows to acme.billing.v1.CreditNoteApprovalService. */
    static final class CreditNoteApprovalHandoff {
        private final CreditNoteApprovalServiceGrpc.CreditNoteApprovalServiceBlockingStub stub;

        CreditNoteApprovalHandoff(ChannelRegistry channels) {
            this.stub = CreditNoteApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.CreditNoteApprovalService"));
        }

        void deliver(Row row) {
            stub.rejectCreditNote(RejectCreditNoteRequest.newBuilder()
                    .setDetails(RejectCreditNoteRequest.Details.newBuilder().setComment(row.message()))
                    .setReason(row.status())
                    .setCreditNote(CreditNote.newBuilder().setNotes(row.collateralId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = CollateralLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.lending.v1.CollateralLifecycleService"));
        var response = reader.activateCollateral(ActivateCollateralRequest.newBuilder().setReason("nightly-export-collateral-id").build());
        Row row = new Row(
                response.getCollateral().getCollateralId(),
                response.getOutcome().getStatus(),
                response.getOutcome().getMessage());
        new CreditNoteApprovalHandoff(channels).deliver(row);
    }
}
