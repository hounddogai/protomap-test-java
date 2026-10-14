package com.acme.finance.ops.taxopsrelay;

import com.acme.billing.v1.CreditNoteApprovalServiceGrpc;
import com.acme.billing.v1.SubmitCreditNoteRequest;
import com.acme.common.v1.PageRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.invoicing.v1.InvoiceTemplateWorkflowServiceGrpc;
import com.acme.invoicing.v1.ListInvoiceTemplateWorkflowsRequest;
import com.acme.localization.v1.LookupTranslationKeyRequest;
import com.acme.localization.v1.TranslationKeyQueryServiceGrpc;
import java.util.Map;

/** Reads acme.billing.v1.CreditNoteApprovalService/SubmitCreditNote and hands what it keeps to the handoff of its kind. */
final class ForwardCreditNoteId {
    private ForwardCreditNoteId() {}

    /** What the job keeps of each SubmitCreditNote response. */
    record Snapshot(String creditNoteId, String correlationId) {}

    /** Where the job hands each row. */
    interface Handoff {
        void write(Snapshot row);
    }

    /** Hands rows to acme.localization.v1.TranslationKeyQueryService. */
    static final class TranslationKeyQueryHandoff implements Handoff {
        private final TranslationKeyQueryServiceGrpc.TranslationKeyQueryServiceBlockingStub stub;

        TranslationKeyQueryHandoff(ChannelRegistry channels) {
            this.stub = TranslationKeyQueryServiceGrpc.newBlockingStub(channels.lookup("acme.localization.v1.TranslationKeyQueryService"));
        }

        @Override
        public void write(Snapshot row) {
            stub.lookupTranslationKey(LookupTranslationKeyRequest.newBuilder()
                    .setTranslationKeyId(row.creditNoteId())
                    .build());
        }
    }

    /** Writes rows to acme.invoicing.v1.InvoiceTemplateWorkflowService. */
    static final class InvoiceTemplateWorkflowHandoff implements Handoff {
        private final InvoiceTemplateWorkflowServiceGrpc.InvoiceTemplateWorkflowServiceBlockingStub stub;

        InvoiceTemplateWorkflowHandoff(ChannelRegistry channels) {
            this.stub = InvoiceTemplateWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.invoicing.v1.InvoiceTemplateWorkflowService"));
        }

        @Override
        public void write(Snapshot row) {
            stub.listInvoiceTemplateWorkflows(ListInvoiceTemplateWorkflowsRequest.newBuilder()
                    .setOrderBy(row.creditNoteId())
                    .setPage(PageRequest.newBuilder().setPageToken(row.correlationId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = CreditNoteApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.CreditNoteApprovalService"));
        var reply = upstream.submitCreditNote(SubmitCreditNoteRequest.newBuilder().setReason("live-forward-credit-note-id").build());
        Snapshot row = new Snapshot(reply.getCreditNote().getCreditNoteId(), reply.getResult().getCorrelationId());
        routeForwardCreditNoteId("invoice-template-workflow", row, Map.of(
                "translation-key-query", new TranslationKeyQueryHandoff(channels),
                "invoice-template-workflow", new InvoiceTemplateWorkflowHandoff(channels)));
    }

    /** Hands a row to the handoff registered for its kind. */
    static void routeForwardCreditNoteId(String kind, Snapshot row, Map<String, Handoff> registry) {
        Handoff handoff = registry.get(kind);
        if (handoff == null) {
            throw new IllegalStateException("nothing registered for " + kind);
        }
        handoff.write(row);
    }
}
