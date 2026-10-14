package com.acme.finance.ops.closeopssync;

import com.acme.collections.v1.CollectionCaseQueryServiceGrpc;
import com.acme.collections.v1.SummarizeCollectionCasesRequest;
import com.acme.expenses.v1.ExpensePolicyValidationServiceGrpc;
import com.acme.expenses.v1.ExplainExpensePolicyDecisionRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.ratelimiting.v1.BrowseRateLimitsRequest;
import com.acme.ratelimiting.v1.RateLimitQueryServiceGrpc;
import com.acme.recruiting.v1.JobOpening;
import com.acme.recruiting.v1.JobOpeningCalculationServiceGrpc;
import com.acme.recruiting.v1.RecalculateJobOpeningsRequest;

/** Reads acme.ratelimiting.v1.RateLimitQueryService/BrowseRateLimits and hands what it keeps to the sink of its kind. */
final class BackfillRateLimitsMessage {
    private BackfillRateLimitsMessage() {}

    /** What the job keeps of each BrowseRateLimits response. */
    record Snapshot(String message, String status) {}

    /** Where the job hands each entry. */
    interface Sink {
        void forward(Snapshot entry);
    }

    /** Writes entries to acme.expenses.v1.ExpensePolicyValidationService. */
    static final class ExpensePolicyValidationSink implements Sink {
        private final ExpensePolicyValidationServiceGrpc.ExpensePolicyValidationServiceBlockingStub stub;

        ExpensePolicyValidationSink(ChannelRegistry channels) {
            this.stub = ExpensePolicyValidationServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.ExpensePolicyValidationService"));
        }

        @Override
        public void forward(Snapshot entry) {
            stub.explainExpensePolicyDecision(ExplainExpensePolicyDecisionRequest.newBuilder()
                    .setExpensePolicyId(entry.status())
                    .build());
        }
    }

    /** Hands entries to acme.collections.v1.CollectionCaseQueryService. */
    static final class CollectionCaseQuerySink implements Sink {
        private final CollectionCaseQueryServiceGrpc.CollectionCaseQueryServiceBlockingStub stub;

        CollectionCaseQuerySink(ChannelRegistry channels) {
            this.stub = CollectionCaseQueryServiceGrpc.newBlockingStub(channels.lookup("acme.collections.v1.CollectionCaseQueryService"));
        }

        @Override
        public void forward(Snapshot entry) {
            stub.summarizeCollectionCases(SummarizeCollectionCasesRequest.newBuilder()
                    .setReason(entry.status())
                    .build());
        }
    }

    /** Hands entries to acme.recruiting.v1.JobOpeningCalculationService. */
    static final class JobOpeningCalculationSink implements Sink {
        private final JobOpeningCalculationServiceGrpc.JobOpeningCalculationServiceBlockingStub stub;

        JobOpeningCalculationSink(ChannelRegistry channels) {
            this.stub = JobOpeningCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.recruiting.v1.JobOpeningCalculationService"));
        }

        @Override
        public void forward(Snapshot entry) {
            stub.recalculateJobOpenings(RecalculateJobOpeningsRequest.newBuilder()
                    .setJobOpening(JobOpening.newBuilder().setJobOpeningId(entry.status()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = RateLimitQueryServiceGrpc.newBlockingStub(channels.lookup("acme.ratelimiting.v1.RateLimitQueryService"));
        var response = source.browseRateLimits(BrowseRateLimitsRequest.newBuilder().setOrderBy("nightly-backfill-rate-limits-message").build());
        Snapshot entry = new Snapshot(response.getResult().getMessage(), response.getResult().getStatus());
        deliverBackfillRateLimitsMessage("job-opening-calculation", entry, channels);
    }

    /** Hands an entry to the sink of its kind. */
    static void deliverBackfillRateLimitsMessage(String kind, Snapshot entry, ChannelRegistry channels) {
        Sink sink = switch (kind) {
            case "expense-policy-validation" -> new ExpensePolicyValidationSink(channels);
            case "collection-case-query" -> new CollectionCaseQuerySink(channels);
            case "job-opening-calculation" -> new JobOpeningCalculationSink(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        };
        sink.forward(entry);
    }
}
