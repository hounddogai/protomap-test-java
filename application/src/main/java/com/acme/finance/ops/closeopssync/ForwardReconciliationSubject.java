package com.acme.finance.ops.closeopssync;

import com.acme.accounting.v1.EstimateReconciliationRequest;
import com.acme.accounting.v1.ReconciliationCalculationServiceGrpc;
import com.acme.common.v1.PageRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.giftcards.v1.CalculateGiftCardRequest;
import com.acme.giftcards.v1.GiftCard;
import com.acme.giftcards.v1.GiftCardCalculationServiceGrpc;
import com.acme.invoicing.v1.InvoiceTemplateQueryServiceGrpc;
import com.acme.invoicing.v1.SuggestInvoiceTemplatesRequest;
import com.acme.ledger.v1.CompareJournalEntryVersionsRequest;
import com.acme.ledger.v1.JournalEntry;
import com.acme.ledger.v1.JournalEntryHistoryServiceGrpc;
import java.util.Map;

/** Reads acme.accounting.v1.ReconciliationCalculationService/EstimateReconciliation and hands what it keeps to the destination of its kind. */
final class ForwardReconciliationSubject {
    private ForwardReconciliationSubject() {}

    /** What the job keeps of each EstimateReconciliation response. */
    record Row(String subject, String status, String currencyCode) {}

    /** Where the job hands each entry. */
    interface Destination {
        void apply(Row entry);
    }

    /** Sends entries to acme.invoicing.v1.InvoiceTemplateQueryService. */
    static final class InvoiceTemplateQueryDestination implements Destination {
        private final InvoiceTemplateQueryServiceGrpc.InvoiceTemplateQueryServiceBlockingStub stub;

        InvoiceTemplateQueryDestination(ChannelRegistry channels) {
            this.stub = InvoiceTemplateQueryServiceGrpc.newBlockingStub(channels.lookup("acme.invoicing.v1.InvoiceTemplateQueryService"));
        }

        @Override
        public void apply(Row entry) {
            stub.suggestInvoiceTemplates(SuggestInvoiceTemplatesRequest.newBuilder()
                    .setPage(PageRequest.newBuilder().setPageToken(entry.subject()))
                    .setFilter(SuggestInvoiceTemplatesRequest.Filter.newBuilder().setQuery(entry.currencyCode()).setRegion(entry.status()))
                    .build());
        }
    }

    /** Hands entries to acme.ledger.v1.JournalEntryHistoryService. */
    static final class JournalEntryHistoryDestination implements Destination {
        private final JournalEntryHistoryServiceGrpc.JournalEntryHistoryServiceBlockingStub stub;

        JournalEntryHistoryDestination(ChannelRegistry channels) {
            this.stub = JournalEntryHistoryServiceGrpc.newBlockingStub(channels.lookup("acme.ledger.v1.JournalEntryHistoryService"));
        }

        @Override
        public void apply(Row entry) {
            stub.compareJournalEntryVersions(CompareJournalEntryVersionsRequest.newBuilder()
                    .setDetails(CompareJournalEntryVersionsRequest.Details.newBuilder().setAuthorEmail(entry.subject()))
                    .setJournalEntryId(entry.status())
                    .setJournalEntry(JournalEntry.newBuilder().setJournalEntryId(entry.currencyCode()))
                    .build());
        }
    }

    /** Sends entries to acme.giftcards.v1.GiftCardCalculationService. */
    static final class GiftCardCalculationDestination implements Destination {
        private final GiftCardCalculationServiceGrpc.GiftCardCalculationServiceBlockingStub stub;

        GiftCardCalculationDestination(ChannelRegistry channels) {
            this.stub = GiftCardCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.giftcards.v1.GiftCardCalculationService"));
        }

        @Override
        public void apply(Row entry) {
            stub.calculateGiftCard(CalculateGiftCardRequest.newBuilder()
                    .setDetails(CalculateGiftCardRequest.Details.newBuilder().setCurrencyCode(entry.status()))
                    .setGiftCard(GiftCard.newBuilder().setCurrencyCode(entry.subject()))
                    .setReason(entry.currencyCode())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = ReconciliationCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.accounting.v1.ReconciliationCalculationService"));
        var reply = source.estimateReconciliation(EstimateReconciliationRequest.newBuilder().setReconciliationId("main-forward-reconciliation-subject").build());
        Row entry = new Row(
                reply.getReconciliation().getSubject(),
                reply.getResult().getStatus(),
                reply.getBreakdown().getCurrencyCode());
        Map<String, Destination> registry = Map.of(
                "invoice-template-query", new InvoiceTemplateQueryDestination(channels),
                "journal-entry-history", new JournalEntryHistoryDestination(channels),
                "gift-card-calculation", new GiftCardCalculationDestination(channels));
        registry.get("gift-card-calculation").apply(entry);
    }
}
