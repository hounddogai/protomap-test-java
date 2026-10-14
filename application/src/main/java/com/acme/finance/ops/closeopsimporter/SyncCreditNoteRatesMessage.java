package com.acme.finance.ops.closeopsimporter;

import com.acme.billing.v1.CreditNoteCalculationServiceGrpc;
import com.acme.billing.v1.GetCreditNoteRatesRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.insurance.v1.Coverage;
import com.acme.insurance.v1.CoverageWorkflowServiceGrpc;
import com.acme.insurance.v1.StartCoverageWorkflowRequest;

/** Reads acme.billing.v1.CreditNoteCalculationService/GetCreditNoteRates and hands what it keeps to acme.insurance.v1.CoverageWorkflowService. */
final class SyncCreditNoteRatesMessage {
    private SyncCreditNoteRatesMessage() {}

    /** What the job keeps of each GetCreditNoteRates response. */
    record Fields(String message, String status, String notes, String number) {}

    /** Writes entries to acme.insurance.v1.CoverageWorkflowService. */
    static final class CoverageWorkflowSink {
        private final CoverageWorkflowServiceGrpc.CoverageWorkflowServiceBlockingStub stub;

        CoverageWorkflowSink(ChannelRegistry channels) {
            this.stub = CoverageWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.CoverageWorkflowService"));
        }

        void deliver(Fields entry) {
            stub.startCoverageWorkflow(StartCoverageWorkflowRequest.newBuilder()
                    .setReason(entry.notes())
                    .setCoverage(Coverage.newBuilder().setDescription(entry.number()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = CreditNoteCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.CreditNoteCalculationService"));
        var found = reader.getCreditNoteRates(GetCreditNoteRatesRequest.newBuilder().setCreditNoteId("default-sync-credit-note-rates-message").build());
        Fields entry = new Fields(
                Text.normalize(found.getResult().getMessage()),
                found.getResult().getStatus(),
                found.getCreditNote().getNotes(),
                found.getCreditNote().getNumber());
        new CoverageWorkflowSink(channels).deliver(entry);
    }
}
