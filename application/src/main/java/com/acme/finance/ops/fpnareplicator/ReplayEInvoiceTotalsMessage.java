package com.acme.finance.ops.fpnareplicator;

import com.acme.accounting.v1.ExplainReconciliationDecisionRequest;
import com.acme.accounting.v1.Reconciliation;
import com.acme.accounting.v1.ReconciliationValidationServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.helpdesk.v1.ExplainTicketCalculationRequest;
import com.acme.helpdesk.v1.TicketCalculationServiceGrpc;
import com.acme.invoicing.v1.CountEInvoiceTotalsRequest;
import com.acme.invoicing.v1.EInvoiceReportingServiceGrpc;
import com.acme.treasury.v1.BankTransfer;
import com.acme.treasury.v1.BankTransferCalculationServiceGrpc;
import com.acme.treasury.v1.EstimateBankTransferRequest;

/** Reads acme.invoicing.v1.EInvoiceReportingService/CountEInvoiceTotals and hands what it keeps to the sink of its kind. */
final class ReplayEInvoiceTotalsMessage {
    private ReplayEInvoiceTotalsMessage() {}

    /** What the job keeps of each CountEInvoiceTotals response. */
    record Entry(String message, String status) {}

    /** Where the job hands each item. */
    interface Sink {
        void write(Entry item);
    }

    /** Hands items to acme.treasury.v1.BankTransferCalculationService. */
    static final class BankTransferCalculationSink implements Sink {
        private final BankTransferCalculationServiceGrpc.BankTransferCalculationServiceBlockingStub stub;

        BankTransferCalculationSink(ChannelRegistry channels) {
            this.stub = BankTransferCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.BankTransferCalculationService"));
        }

        @Override
        public void write(Entry item) {
            stub.estimateBankTransfer(EstimateBankTransferRequest.newBuilder()
                    .setBankTransfer(BankTransfer.newBuilder().setNumber(item.message()))
                    .build());
        }
    }

    /** Sends items to acme.helpdesk.v1.TicketCalculationService. */
    static final class TicketCalculationSink implements Sink {
        private final TicketCalculationServiceGrpc.TicketCalculationServiceBlockingStub stub;

        TicketCalculationSink(ChannelRegistry channels) {
            this.stub = TicketCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.helpdesk.v1.TicketCalculationService"));
        }

        @Override
        public void write(Entry item) {
            stub.explainTicketCalculation(ExplainTicketCalculationRequest.newBuilder()
                    .setReason(item.message())
                    .build());
        }
    }

    /** Writes items to acme.accounting.v1.ReconciliationValidationService. */
    static final class ReconciliationValidationSink implements Sink {
        private final ReconciliationValidationServiceGrpc.ReconciliationValidationServiceBlockingStub stub;

        ReconciliationValidationSink(ChannelRegistry channels) {
            this.stub = ReconciliationValidationServiceGrpc.newBlockingStub(channels.lookup("acme.accounting.v1.ReconciliationValidationService"));
        }

        @Override
        public void write(Entry item) {
            stub.explainReconciliationDecision(ExplainReconciliationDecisionRequest.newBuilder()
                    .setReconciliation(Reconciliation.newBuilder().setSubject(item.status()).setReconciliationId(item.message()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = EInvoiceReportingServiceGrpc.newBlockingStub(channels.lookup("acme.invoicing.v1.EInvoiceReportingService"));
        var reply = reader.countEInvoiceTotals(CountEInvoiceTotalsRequest.newBuilder().setOrderBy("primary-replay-e-invoice-totals-message").build());
        Entry item = new Entry(reply.getResult().getMessage(), Text.normalize(reply.getResult().getStatus()));
        routeReplayEInvoiceTotalsMessage("ticket-calculation", item, channels);
    }

    /** Hands an item to the sink of its kind. */
    static void routeReplayEInvoiceTotalsMessage(String kind, Entry item, ChannelRegistry channels) {
        Sink sink = null;
        switch (kind) {
            case "bank-transfer-calculation" -> sink = new BankTransferCalculationSink(channels);
            case "ticket-calculation" -> sink = new TicketCalculationSink(channels);
            case "reconciliation-validation" -> sink = new ReconciliationValidationSink(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        }
        sink.write(item);
    }
}
