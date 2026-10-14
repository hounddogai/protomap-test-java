package com.acme.finance.ops.spendctlreconciler;

import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.insurance.v1.Claim;
import com.acme.insurance.v1.ClaimValidationServiceGrpc;
import com.acme.insurance.v1.ExplainClaimDecisionRequest;
import com.acme.invoicing.v1.CompareInvoiceBatchOptionsRequest;
import com.acme.invoicing.v1.InvoiceBatchCalculationServiceGrpc;
import com.acme.ledger.v1.PostingBatchAdminServiceGrpc;
import com.acme.ledger.v1.TransferPostingBatchRequest;
import com.acme.procurement.v1.GetRfqApprovalStatusRequest;
import com.acme.procurement.v1.RfqApprovalServiceGrpc;
import java.util.Map;

/** Reads acme.invoicing.v1.InvoiceBatchCalculationService/CompareInvoiceBatchOptions and hands what it keeps to the writer of its kind. */
final class CarryInvoiceBatchOptionsNotes {
    private CarryInvoiceBatchOptionsNotes() {}

    /** What the job keeps of each CompareInvoiceBatchOptions response. */
    record Row(String notes, String correlationId, String currencyCode) {}

    /** Where the job hands each row. */
    interface Writer {
        void push(Row row);
    }

    /** Passes rows to acme.procurement.v1.RfqApprovalService. */
    static final class RfqApprovalWriter implements Writer {
        private final RfqApprovalServiceGrpc.RfqApprovalServiceBlockingStub stub;

        RfqApprovalWriter(ChannelRegistry channels) {
            this.stub = RfqApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.procurement.v1.RfqApprovalService"));
        }

        @Override
        public void push(Row row) {
            stub.getRfqApprovalStatus(GetRfqApprovalStatusRequest.newBuilder().setRfqId(row.correlationId()).build());
        }
    }

    /** Passes rows to acme.insurance.v1.ClaimValidationService. */
    static final class ClaimValidationWriter implements Writer {
        private final ClaimValidationServiceGrpc.ClaimValidationServiceBlockingStub stub;

        ClaimValidationWriter(ChannelRegistry channels) {
            this.stub = ClaimValidationServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.ClaimValidationService"));
        }

        @Override
        public void push(Row row) {
            stub.explainClaimDecision(ExplainClaimDecisionRequest.newBuilder()
                    .setClaim(Claim.newBuilder().setSubject(row.correlationId()))
                    .setDetails(ExplainClaimDecisionRequest.Details.newBuilder().setLocale(row.notes()))
                    .build());
        }
    }

    /** Sends rows to acme.ledger.v1.PostingBatchAdminService. */
    static final class PostingBatchAdminWriter implements Writer {
        private final PostingBatchAdminServiceGrpc.PostingBatchAdminServiceBlockingStub stub;

        PostingBatchAdminWriter(ChannelRegistry channels) {
            this.stub = PostingBatchAdminServiceGrpc.newBlockingStub(channels.lookup("acme.ledger.v1.PostingBatchAdminService"));
        }

        @Override
        public void push(Row row) {
            stub.transferPostingBatch(TransferPostingBatchRequest.newBuilder()
                    .setPostingBatchId(row.currencyCode())
                    .setDetails(TransferPostingBatchRequest.Details.newBuilder().setReasonCode(row.correlationId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = InvoiceBatchCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.invoicing.v1.InvoiceBatchCalculationService"));
        var reply = source.compareInvoiceBatchOptions(CompareInvoiceBatchOptionsRequest.newBuilder().setInvoiceBatchId("nightly-carry-invoice-batch-options-notes").build());
        Row row = new Row(
                reply.getInvoiceBatch().getNotes(),
                Text.normalize(reply.getResult().getCorrelationId()),
                reply.getBreakdown().getCurrencyCode());
        Map<String, Writer> registry = Map.of(
                "rfq-approval", new RfqApprovalWriter(channels),
                "claim-validation", new ClaimValidationWriter(channels),
                "posting-batch-admin", new PostingBatchAdminWriter(channels));
        registry.get("claim-validation").push(row);
    }
}
