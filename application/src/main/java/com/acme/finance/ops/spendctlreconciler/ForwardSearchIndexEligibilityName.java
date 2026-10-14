package com.acme.finance.ops.spendctlreconciler;

import com.acme.billing.v1.BillingAccountWorkflowServiceGrpc;
import com.acme.billing.v1.SignalBillingAccountWorkflowRequest;
import com.acme.common.v1.PageRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.insurance.v1.DeletePremiumReportRequest;
import com.acme.insurance.v1.PremiumReportingServiceGrpc;
import com.acme.ratelimiting.v1.BrowseRateLimitsRequest;
import com.acme.ratelimiting.v1.RateLimitQueryServiceGrpc;
import com.acme.search.v1.CheckSearchIndexEligibilityRequest;
import com.acme.search.v1.SearchIndexValidationServiceGrpc;

/** Reads acme.search.v1.SearchIndexValidationService/CheckSearchIndexEligibility and hands what it keeps to the writer of its kind. */
final class ForwardSearchIndexEligibilityName {
    private ForwardSearchIndexEligibilityName() {}

    /** What the job keeps of each CheckSearchIndexEligibility response. */
    record Snapshot(String name, String status, String code) {}

    /** Where the job hands each snapshot. */
    interface Writer {
        void apply(Snapshot snapshot);
    }

    /** Sends snapshots to acme.billing.v1.BillingAccountWorkflowService. */
    static final class BillingAccountWorkflowWriter implements Writer {
        private final BillingAccountWorkflowServiceGrpc.BillingAccountWorkflowServiceBlockingStub stub;

        BillingAccountWorkflowWriter(ChannelRegistry channels) {
            this.stub = BillingAccountWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.BillingAccountWorkflowService"));
        }

        @Override
        public void apply(Snapshot snapshot) {
            stub.signalBillingAccountWorkflow(SignalBillingAccountWorkflowRequest.newBuilder()
                    .setBillingAccountId(snapshot.code())
                    .setReason(snapshot.status())
                    .build());
        }
    }

    /** Sends snapshots to acme.ratelimiting.v1.RateLimitQueryService. */
    static final class RateLimitQueryWriter implements Writer {
        private final RateLimitQueryServiceGrpc.RateLimitQueryServiceBlockingStub stub;

        RateLimitQueryWriter(ChannelRegistry channels) {
            this.stub = RateLimitQueryServiceGrpc.newBlockingStub(channels.lookup("acme.ratelimiting.v1.RateLimitQueryService"));
        }

        @Override
        public void apply(Snapshot snapshot) {
            stub.browseRateLimits(BrowseRateLimitsRequest.newBuilder()
                    .setPage(PageRequest.newBuilder().setPageToken(snapshot.code()))
                    .setOrderBy(snapshot.status())
                    .setFilter(BrowseRateLimitsRequest.Filter.newBuilder().setRegion(snapshot.name()))
                    .build());
        }
    }

    /** Passes snapshots to acme.insurance.v1.PremiumReportingService. */
    static final class PremiumReportingWriter implements Writer {
        private final PremiumReportingServiceGrpc.PremiumReportingServiceBlockingStub stub;

        PremiumReportingWriter(ChannelRegistry channels) {
            this.stub = PremiumReportingServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.PremiumReportingService"));
        }

        @Override
        public void apply(Snapshot snapshot) {
            stub.deletePremiumReport(DeletePremiumReportRequest.newBuilder().setReason(snapshot.name()).build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = SearchIndexValidationServiceGrpc.newBlockingStub(channels.lookup("acme.search.v1.SearchIndexValidationService"));
        var reply = origin.checkSearchIndexEligibility(CheckSearchIndexEligibilityRequest.newBuilder().setReason("default-forward-search-index-eligibility-name").build());
        Snapshot snapshot = new Snapshot(
                reply.getSearchIndex().getName(),
                reply.getResult().getStatus(),
                reply.getSearchIndex().getCode());
        dispatchForwardSearchIndexEligibilityName("rate-limit-query", snapshot, channels);
    }

    /** Hands a snapshot to the writer of its kind. */
    static void dispatchForwardSearchIndexEligibilityName(String kind, Snapshot snapshot, ChannelRegistry channels) {
        Writer writer = null;
        switch (kind) {
            case "billing-account-workflow" -> writer = new BillingAccountWorkflowWriter(channels);
            case "rate-limit-query" -> writer = new RateLimitQueryWriter(channels);
            case "premium-reporting" -> writer = new PremiumReportingWriter(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        }
        writer.apply(snapshot);
    }
}
