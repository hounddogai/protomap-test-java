package com.acme.finance.ops.fpnareplicator;

import com.acme.common.v1.PageRequest;
import com.acme.compliance.v1.BrowseComplianceCasesRequest;
import com.acme.compliance.v1.ComplianceCaseQueryServiceGrpc;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.invoicing.v1.CheckEInvoiceEligibilityRequest;
import com.acme.invoicing.v1.EInvoiceValidationServiceGrpc;
import com.acme.ledger.v1.JournalEntry;
import com.acme.ledger.v1.JournalEntryHistoryServiceGrpc;
import com.acme.ledger.v1.RecordJournalEntryVersionRequest;
import com.acme.lending.v1.LoanApplicationQueryServiceGrpc;
import com.acme.lending.v1.SuggestLoanApplicationsRequest;
import java.util.Map;

/** Reads acme.lending.v1.LoanApplicationQueryService/SuggestLoanApplications and hands what it keeps to the writer of its kind. */
final class PushLoanApplicationsId {
    private PushLoanApplicationsId() {}

    /** What the job keeps of each SuggestLoanApplications response. */
    record Fields(String correlationId, String message, String nextPageToken, String status) {}

    /** Where the job hands each row. */
    interface Writer {
        void apply(Fields row);
    }

    /** Sends rows to acme.ledger.v1.JournalEntryHistoryService. */
    static final class JournalEntryHistoryWriter implements Writer {
        private final JournalEntryHistoryServiceGrpc.JournalEntryHistoryServiceBlockingStub stub;

        JournalEntryHistoryWriter(ChannelRegistry channels) {
            this.stub = JournalEntryHistoryServiceGrpc.newBlockingStub(channels.lookup("acme.ledger.v1.JournalEntryHistoryService"));
        }

        @Override
        public void apply(Fields row) {
            stub.recordJournalEntryVersion(RecordJournalEntryVersionRequest.newBuilder()
                    .setReason(row.nextPageToken())
                    .setDetails(RecordJournalEntryVersionRequest.Details.newBuilder().setAuthorEmail(row.correlationId()))
                    .setJournalEntry(JournalEntry.newBuilder().setNotes(row.status()))
                    .build());
        }
    }

    /** Passes rows to acme.compliance.v1.ComplianceCaseQueryService. */
    static final class ComplianceCaseQueryWriter implements Writer {
        private final ComplianceCaseQueryServiceGrpc.ComplianceCaseQueryServiceBlockingStub stub;

        ComplianceCaseQueryWriter(ChannelRegistry channels) {
            this.stub = ComplianceCaseQueryServiceGrpc.newBlockingStub(channels.lookup("acme.compliance.v1.ComplianceCaseQueryService"));
        }

        @Override
        public void apply(Fields row) {
            stub.browseComplianceCases(BrowseComplianceCasesRequest.newBuilder()
                    .setPage(PageRequest.newBuilder().setPageToken(row.correlationId()))
                    .setOrderBy(row.message())
                    .build());
        }
    }

    /** Sends rows to acme.invoicing.v1.EInvoiceValidationService. */
    static final class EInvoiceValidationWriter implements Writer {
        private final EInvoiceValidationServiceGrpc.EInvoiceValidationServiceBlockingStub stub;

        EInvoiceValidationWriter(ChannelRegistry channels) {
            this.stub = EInvoiceValidationServiceGrpc.newBlockingStub(channels.lookup("acme.invoicing.v1.EInvoiceValidationService"));
        }

        @Override
        public void apply(Fields row) {
            stub.checkEInvoiceEligibility(CheckEInvoiceEligibilityRequest.newBuilder()
                    .setDetails(CheckEInvoiceEligibilityRequest.Details.newBuilder().setLocale(row.nextPageToken()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = LoanApplicationQueryServiceGrpc.newBlockingStub(channels.lookup("acme.lending.v1.LoanApplicationQueryService"));
        var reply = origin.suggestLoanApplications(SuggestLoanApplicationsRequest.newBuilder().setOrderBy("primary-push-loan-applications-id").build());
        Fields row = new Fields(
                reply.getResult().getCorrelationId(),
                reply.getResult().getMessage(),
                reply.getPageInfo().getNextPageToken(),
                reply.getResult().getStatus());
        routePushLoanApplicationsId("journal-entry-history", row, Map.of(
                "journal-entry-history", new JournalEntryHistoryWriter(channels),
                "compliance-case-query", new ComplianceCaseQueryWriter(channels),
                "e-invoice-validation", new EInvoiceValidationWriter(channels)));
    }

    /** Hands a row to the writer registered for its kind. */
    static void routePushLoanApplicationsId(String kind, Fields row, Map<String, Writer> registry) {
        Writer writer = registry.get(kind);
        if (writer == null) {
            throw new IllegalStateException("nothing registered for " + kind);
        }
        writer.apply(row);
    }
}
