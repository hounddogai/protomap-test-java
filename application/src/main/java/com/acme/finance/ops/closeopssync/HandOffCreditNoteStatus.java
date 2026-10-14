package com.acme.finance.ops.closeopssync;

import com.acme.billing.v1.CreditNoteValidationServiceGrpc;
import com.acme.billing.v1.PreviewCreditNoteRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.financeportal.v1.CloseChecklistWorkflowServiceGrpc;
import com.acme.financeportal.v1.StartCloseChecklistWorkflowRequest;
import com.acme.shows.v1.FindShowsRequest;
import com.acme.shows.v1.ShowQueryServiceGrpc;
import java.util.Map;

/** Reads acme.billing.v1.CreditNoteValidationService/PreviewCreditNote and hands what it keeps to the sink of its kind. */
final class HandOffCreditNoteStatus {
    private HandOffCreditNoteStatus() {}

    /** What the job keeps of each PreviewCreditNote response. */
    record Row(String status, String referenceId, String correlationId, String number) {}

    /** Where the job hands each row. */
    interface Sink {
        void push(Row row);
    }

    /** Writes rows to acme.financeportal.v1.CloseChecklistWorkflowService. */
    static final class CloseChecklistWorkflowSink implements Sink {
        private final CloseChecklistWorkflowServiceGrpc.CloseChecklistWorkflowServiceBlockingStub stub;

        CloseChecklistWorkflowSink(ChannelRegistry channels) {
            this.stub = CloseChecklistWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.financeportal.v1.CloseChecklistWorkflowService"));
        }

        @Override
        public void push(Row row) {
            stub.startCloseChecklistWorkflow(StartCloseChecklistWorkflowRequest.newBuilder()
                    .setReason(row.correlationId())
                    .build());
        }
    }

    /** Hands rows to acme.shows.v1.ShowQueryService. */
    static final class ShowQuerySink implements Sink {
        private final ShowQueryServiceGrpc.ShowQueryServiceBlockingStub stub;

        ShowQuerySink(ChannelRegistry channels) {
            this.stub = ShowQueryServiceGrpc.newBlockingStub(channels.lookup("acme.shows.v1.ShowQueryService"));
        }

        @Override
        public void push(Row row) {
            stub.findShows(FindShowsRequest.newBuilder()
                    .setFilter(FindShowsRequest.Filter.newBuilder().setQuery(row.referenceId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = CreditNoteValidationServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.CreditNoteValidationService"));
        var reply = source.previewCreditNote(PreviewCreditNoteRequest.newBuilder().setCreditNoteId("default-hand-off-credit-note-status").build());
        Row row = new Row(
                reply.getOutcome().getStatus(),
                Text.normalize(reply.getOutcome().getReferenceId()),
                reply.getResult().getCorrelationId(),
                reply.getCreditNote().getNumber());
        Map<String, Sink> registry = Map.of(
                "close-checklist-workflow", new CloseChecklistWorkflowSink(channels),
                "show-query", new ShowQuerySink(channels));
        registry.get("show-query").push(row);
    }
}
