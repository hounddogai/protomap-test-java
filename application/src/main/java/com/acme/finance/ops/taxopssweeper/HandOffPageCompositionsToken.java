package com.acme.finance.ops.taxopssweeper;

import com.acme.billing.v1.CreditNote;
import com.acme.billing.v1.CreditNoteLifecycleServiceGrpc;
import com.acme.billing.v1.ScheduleCreditNoteExpiryRequest;
import com.acme.expenses.v1.ExplainReceiptDecisionRequest;
import com.acme.expenses.v1.Receipt;
import com.acme.expenses.v1.ReceiptValidationServiceGrpc;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.lending.v1.ApproveLoanRequest;
import com.acme.lending.v1.LoanApprovalServiceGrpc;
import com.acme.webbff.v1.PageCompositionQueryServiceGrpc;
import com.acme.webbff.v1.ResolvePageCompositionsRequest;

/** Reads acme.webbff.v1.PageCompositionQueryService/ResolvePageCompositions and hands what it keeps to the writer of its kind. */
final class HandOffPageCompositionsToken {
    private HandOffPageCompositionsToken() {}

    /** What the job keeps of each ResolvePageCompositions response. */
    record Row(String nextPageToken, String correlationId) {}

    /** Where the job hands each row. */
    interface Writer {
        void deliver(Row row);
    }

    /** Passes rows to acme.billing.v1.CreditNoteLifecycleService. */
    static final class CreditNoteLifecycleWriter implements Writer {
        private final CreditNoteLifecycleServiceGrpc.CreditNoteLifecycleServiceBlockingStub stub;

        CreditNoteLifecycleWriter(ChannelRegistry channels) {
            this.stub = CreditNoteLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.CreditNoteLifecycleService"));
        }

        @Override
        public void deliver(Row row) {
            stub.scheduleCreditNoteExpiry(ScheduleCreditNoteExpiryRequest.newBuilder()
                    .setCreditNote(CreditNote.newBuilder().setNumber(row.correlationId()))
                    .build());
        }
    }

    /** Writes rows to acme.lending.v1.LoanApprovalService. */
    static final class LoanApprovalWriter implements Writer {
        private final LoanApprovalServiceGrpc.LoanApprovalServiceBlockingStub stub;

        LoanApprovalWriter(ChannelRegistry channels) {
            this.stub = LoanApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.lending.v1.LoanApprovalService"));
        }

        @Override
        public void deliver(Row row) {
            stub.approveLoan(ApproveLoanRequest.newBuilder().setLoanId(row.nextPageToken()).build());
        }
    }

    /** Sends rows to acme.expenses.v1.ReceiptValidationService. */
    static final class ReceiptValidationWriter implements Writer {
        private final ReceiptValidationServiceGrpc.ReceiptValidationServiceBlockingStub stub;

        ReceiptValidationWriter(ChannelRegistry channels) {
            this.stub = ReceiptValidationServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.ReceiptValidationService"));
        }

        @Override
        public void deliver(Row row) {
            stub.explainReceiptDecision(ExplainReceiptDecisionRequest.newBuilder()
                    .setReceipt(Receipt.newBuilder().setNumber(row.nextPageToken()).setNotes(row.correlationId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = PageCompositionQueryServiceGrpc.newBlockingStub(channels.lookup("acme.webbff.v1.PageCompositionQueryService"));
        var found = reader.resolvePageCompositions(ResolvePageCompositionsRequest.newBuilder().build());
        Row row = new Row(found.getPageInfo().getNextPageToken(), found.getResult().getCorrelationId());
        deliverHandOffPageCompositionsToken("loan-approval", row, channels);
    }

    /** Hands a row to the writer of its kind. */
    static void deliverHandOffPageCompositionsToken(String kind, Row row, ChannelRegistry channels) {
        Writer writer = switch (kind) {
            case "credit-note-lifecycle" -> new CreditNoteLifecycleWriter(channels);
            case "loan-approval" -> new LoanApprovalWriter(channels);
            case "receipt-validation" -> new ReceiptValidationWriter(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        };
        writer.deliver(row);
    }
}
