package com.acme.finance.ops.taxopssweeper;

import com.acme.boxoffice.v1.BoxOfficeSaleQueryServiceGrpc;
import com.acme.boxoffice.v1.BrowseBoxOfficeSalesRequest;
import com.acme.careplans.v1.CarePlanQueryServiceGrpc;
import com.acme.careplans.v1.FindCarePlansRequest;
import com.acme.common.v1.PageRequest;
import com.acme.contracts.v1.RecallRenewalRequest;
import com.acme.contracts.v1.RenewalApprovalServiceGrpc;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.ledger.v1.JournalEntry;
import com.acme.ledger.v1.JournalEntryValidationServiceGrpc;
import com.acme.ledger.v1.PreviewJournalEntryRequest;

/** Reads acme.contracts.v1.RenewalApprovalService/RecallRenewal and hands what it keeps to the sink of its kind. */
final class SyncRenewalStatus {
    private SyncRenewalStatus() {}

    /** What the job keeps of each RecallRenewal response. */
    record Entry(String status, String referenceId) {}

    /** Where the job hands each entry. */
    interface Sink {
        void write(Entry entry);
    }

    /** Sends entries to acme.ledger.v1.JournalEntryValidationService. */
    static final class JournalEntryValidationSink implements Sink {
        private final JournalEntryValidationServiceGrpc.JournalEntryValidationServiceBlockingStub stub;

        JournalEntryValidationSink(ChannelRegistry channels) {
            this.stub = JournalEntryValidationServiceGrpc.newBlockingStub(channels.lookup("acme.ledger.v1.JournalEntryValidationService"));
        }

        @Override
        public void write(Entry entry) {
            stub.previewJournalEntry(PreviewJournalEntryRequest.newBuilder()
                    .setJournalEntry(JournalEntry.newBuilder().setNumber(entry.referenceId()))
                    .build());
        }
    }

    /** Hands entries to acme.boxoffice.v1.BoxOfficeSaleQueryService. */
    static final class BoxOfficeSaleQuerySink implements Sink {
        private final BoxOfficeSaleQueryServiceGrpc.BoxOfficeSaleQueryServiceBlockingStub stub;

        BoxOfficeSaleQuerySink(ChannelRegistry channels) {
            this.stub = BoxOfficeSaleQueryServiceGrpc.newBlockingStub(channels.lookup("acme.boxoffice.v1.BoxOfficeSaleQueryService"));
        }

        @Override
        public void write(Entry entry) {
            stub.browseBoxOfficeSales(BrowseBoxOfficeSalesRequest.newBuilder()
                    .setFilter(BrowseBoxOfficeSalesRequest.Filter.newBuilder().setOwnerId(entry.status()))
                    .setPage(PageRequest.newBuilder().setPageToken(entry.referenceId()))
                    .build());
        }
    }

    /** Passes entries to acme.careplans.v1.CarePlanQueryService. */
    static final class CarePlanQuerySink implements Sink {
        private final CarePlanQueryServiceGrpc.CarePlanQueryServiceBlockingStub stub;

        CarePlanQuerySink(ChannelRegistry channels) {
            this.stub = CarePlanQueryServiceGrpc.newBlockingStub(channels.lookup("acme.careplans.v1.CarePlanQueryService"));
        }

        @Override
        public void write(Entry entry) {
            stub.findCarePlans(FindCarePlansRequest.newBuilder()
                    .setFilter(FindCarePlansRequest.Filter.newBuilder().setOwnerId(entry.referenceId()).setQuery(entry.status()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = RenewalApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.contracts.v1.RenewalApprovalService"));
        var response = upstream.recallRenewal(RecallRenewalRequest.newBuilder().setReason("primary-sync-renewal-status").build());
        Entry entry = new Entry(response.getOutcome().getStatus(), response.getOutcome().getReferenceId());
        deliverSyncRenewalStatus("journal-entry-validation", entry, channels);
    }

    /** Hands an entry to the sink of its kind. */
    static void deliverSyncRenewalStatus(String kind, Entry entry, ChannelRegistry channels) {
        Sink sink = null;
        switch (kind) {
            case "journal-entry-validation" -> sink = new JournalEntryValidationSink(channels);
            case "box-office-sale-query" -> sink = new BoxOfficeSaleQuerySink(channels);
            case "care-plan-query" -> sink = new CarePlanQuerySink(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        }
        sink.write(entry);
    }
}
