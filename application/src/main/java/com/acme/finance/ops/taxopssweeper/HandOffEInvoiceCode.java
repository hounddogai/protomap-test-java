package com.acme.finance.ops.taxopssweeper;

import com.acme.budgeting.v1.ForecastValidationServiceGrpc;
import com.acme.budgeting.v1.NormalizeForecastRequest;
import com.acme.collections.v1.EscalateWriteOffRequest;
import com.acme.collections.v1.WriteOff;
import com.acme.collections.v1.WriteOffApprovalServiceGrpc;
import com.acme.expenses.v1.ApproveReceiptRequest;
import com.acme.expenses.v1.ReceiptApprovalServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.invoicing.v1.CalculateEInvoiceRequest;
import com.acme.invoicing.v1.EInvoiceCalculationServiceGrpc;

/** Reads acme.invoicing.v1.EInvoiceCalculationService/CalculateEInvoice and hands what it keeps to the handoff of its kind. */
final class HandOffEInvoiceCode {
    private HandOffEInvoiceCode() {}

    /** What the job keeps of each CalculateEInvoice response. */
    record Snapshot(String currencyCode, String status) {}

    /** Where the job hands each item. */
    interface Handoff {
        void send(Snapshot item);
    }

    /** Hands items to acme.budgeting.v1.ForecastValidationService. */
    static final class ForecastValidationHandoff implements Handoff {
        private final ForecastValidationServiceGrpc.ForecastValidationServiceBlockingStub stub;

        ForecastValidationHandoff(ChannelRegistry channels) {
            this.stub = ForecastValidationServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.ForecastValidationService"));
        }

        @Override
        public void send(Snapshot item) {
            stub.normalizeForecast(NormalizeForecastRequest.newBuilder().setReason(item.currencyCode()).build());
        }
    }

    /** Sends items to acme.expenses.v1.ReceiptApprovalService. */
    static final class ReceiptApprovalHandoff implements Handoff {
        private final ReceiptApprovalServiceGrpc.ReceiptApprovalServiceBlockingStub stub;

        ReceiptApprovalHandoff(ChannelRegistry channels) {
            this.stub = ReceiptApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.ReceiptApprovalService"));
        }

        @Override
        public void send(Snapshot item) {
            stub.approveReceipt(ApproveReceiptRequest.newBuilder()
                    .setDetails(ApproveReceiptRequest.Details.newBuilder().setComment(item.status()))
                    .setReceiptId(item.currencyCode())
                    .build());
        }
    }

    /** Writes items to acme.collections.v1.WriteOffApprovalService. */
    static final class WriteOffApprovalHandoff implements Handoff {
        private final WriteOffApprovalServiceGrpc.WriteOffApprovalServiceBlockingStub stub;

        WriteOffApprovalHandoff(ChannelRegistry channels) {
            this.stub = WriteOffApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.collections.v1.WriteOffApprovalService"));
        }

        @Override
        public void send(Snapshot item) {
            stub.escalateWriteOff(EscalateWriteOffRequest.newBuilder()
                    .setWriteOff(WriteOff.newBuilder().setNotes(item.currencyCode()).setWriteOffId(item.status()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = EInvoiceCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.invoicing.v1.EInvoiceCalculationService"));
        var found = upstream.calculateEInvoice(CalculateEInvoiceRequest.newBuilder().setEInvoiceId("primary-hand-off-e-invoice-code").build());
        Snapshot item = new Snapshot(
                Text.normalize(found.getBreakdown().getCurrencyCode()),
                Text.normalize(found.getResult().getStatus()));
        dispatchHandOffEInvoiceCode("forecast-validation", item, channels);
    }

    /** Hands an item to the handoff of its kind. */
    static void dispatchHandOffEInvoiceCode(String kind, Snapshot item, ChannelRegistry channels) {
        Handoff handoff = null;
        switch (kind) {
            case "forecast-validation" -> handoff = new ForecastValidationHandoff(channels);
            case "receipt-approval" -> handoff = new ReceiptApprovalHandoff(channels);
            case "write-off-approval" -> handoff = new WriteOffApprovalHandoff(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        }
        handoff.send(item);
    }
}
