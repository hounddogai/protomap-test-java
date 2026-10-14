package com.acme.finance.ops.fpnareplicator;

import com.acme.compliance.v1.AttestationApprovalServiceGrpc;
import com.acme.compliance.v1.DelegateAttestationApprovalRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.fuel.v1.EstimateFuelCardRequest;
import com.acme.fuel.v1.FuelCard;
import com.acme.fuel.v1.FuelCardCalculationServiceGrpc;
import com.acme.invoicing.v1.InvoiceTemplateLifecycleServiceGrpc;
import com.acme.invoicing.v1.TerminateInvoiceTemplateRequest;
import com.acme.ledger.v1.LedgerAccountHistoryServiceGrpc;
import com.acme.ledger.v1.RecordLedgerAccountVersionRequest;

/** Reads acme.ledger.v1.LedgerAccountHistoryService/RecordLedgerAccountVersion and hands what it keeps to the sink of its kind. */
final class MirrorLedgerAccountVersionId {
    private MirrorLedgerAccountVersionId() {}

    /** What the job keeps of each RecordLedgerAccountVersion response. */
    record Row(String referenceId, String message) {}

    /** Where the job hands each entry. */
    interface Sink {
        void send(Row entry);
    }

    /** Writes entries to acme.invoicing.v1.InvoiceTemplateLifecycleService. */
    static final class InvoiceTemplateLifecycleSink implements Sink {
        private final InvoiceTemplateLifecycleServiceGrpc.InvoiceTemplateLifecycleServiceBlockingStub stub;

        InvoiceTemplateLifecycleSink(ChannelRegistry channels) {
            this.stub = InvoiceTemplateLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.invoicing.v1.InvoiceTemplateLifecycleService"));
        }

        @Override
        public void send(Row entry) {
            stub.terminateInvoiceTemplate(TerminateInvoiceTemplateRequest.newBuilder()
                    .setReason(entry.message())
                    .setDetails(TerminateInvoiceTemplateRequest.Details.newBuilder().setReasonCode(entry.referenceId()))
                    .build());
        }
    }

    /** Passes entries to acme.fuel.v1.FuelCardCalculationService. */
    static final class FuelCardCalculationSink implements Sink {
        private final FuelCardCalculationServiceGrpc.FuelCardCalculationServiceBlockingStub stub;

        FuelCardCalculationSink(ChannelRegistry channels) {
            this.stub = FuelCardCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.fuel.v1.FuelCardCalculationService"));
        }

        @Override
        public void send(Row entry) {
            stub.estimateFuelCard(EstimateFuelCardRequest.newBuilder()
                    .setFuelCard(FuelCard.newBuilder().setFuelCardId(entry.message()))
                    .build());
        }
    }

    /** Sends entries to acme.compliance.v1.AttestationApprovalService. */
    static final class AttestationApprovalSink implements Sink {
        private final AttestationApprovalServiceGrpc.AttestationApprovalServiceBlockingStub stub;

        AttestationApprovalSink(ChannelRegistry channels) {
            this.stub = AttestationApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.compliance.v1.AttestationApprovalService"));
        }

        @Override
        public void send(Row entry) {
            stub.delegateAttestationApproval(DelegateAttestationApprovalRequest.newBuilder()
                    .setAttestationId(entry.message())
                    .setDetails(DelegateAttestationApprovalRequest.Details.newBuilder().setComment(entry.referenceId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = LedgerAccountHistoryServiceGrpc.newBlockingStub(channels.lookup("acme.ledger.v1.LedgerAccountHistoryService"));
        var got = upstream.recordLedgerAccountVersion(RecordLedgerAccountVersionRequest.newBuilder().setLedgerAccountId("default-mirror-ledger-account-version-id").build());
        Row entry = new Row(
                Text.normalize(got.getOutcome().getReferenceId()),
                Text.normalize(got.getResult().getMessage()));
        Sink[] chain = {
            new InvoiceTemplateLifecycleSink(channels),
            new FuelCardCalculationSink(channels),
            new AttestationApprovalSink(channels)
        };
        chain[1].send(entry);
    }
}
