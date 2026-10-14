package com.acme.finance.ops.taxopssweeper;

import com.acme.assets.v1.DisposalReportingServiceGrpc;
import com.acme.assets.v1.ListDisposalReportsRequest;
import com.acme.authorization.v1.AccessPolicy;
import com.acme.authorization.v1.AccessPolicyValidationServiceGrpc;
import com.acme.authorization.v1.ScoreAccessPolicyRequest;
import com.acme.budgeting.v1.BudgetLineReportingServiceGrpc;
import com.acme.budgeting.v1.GenerateBudgetLineReportRequest;
import com.acme.expenses.v1.LookupReceiptRequest;
import com.acme.expenses.v1.ReceiptQueryServiceGrpc;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.performance.v1.BrowseReviewsRequest;
import com.acme.performance.v1.ReviewQueryServiceGrpc;

/** Reads acme.expenses.v1.ReceiptQueryService/LookupReceipt and hands what it keeps to the handoff of its kind. */
final class RouteReceiptStatus {
    private RouteReceiptStatus() {}

    /** What the job keeps of each LookupReceipt response. */
    record Entry(String status, String notes) {}

    /** Where the job hands each row. */
    interface Handoff {
        void send(Entry row);
    }

    /** Hands rows to acme.authorization.v1.AccessPolicyValidationService. */
    static final class AccessPolicyValidationHandoff implements Handoff {
        private final AccessPolicyValidationServiceGrpc.AccessPolicyValidationServiceBlockingStub stub;

        AccessPolicyValidationHandoff(ChannelRegistry channels) {
            this.stub = AccessPolicyValidationServiceGrpc.newBlockingStub(channels.lookup("acme.authorization.v1.AccessPolicyValidationService"));
        }

        @Override
        public void send(Entry row) {
            stub.scoreAccessPolicy(ScoreAccessPolicyRequest.newBuilder()
                    .setAccessPolicy(AccessPolicy.newBuilder().setDescription(row.status()))
                    .setDetails(ScoreAccessPolicyRequest.Details.newBuilder().setCurrencyCode(row.notes()))
                    .build());
        }
    }

    /** Hands rows to acme.budgeting.v1.BudgetLineReportingService. */
    static final class BudgetLineReportingHandoff implements Handoff {
        private final BudgetLineReportingServiceGrpc.BudgetLineReportingServiceBlockingStub stub;

        BudgetLineReportingHandoff(ChannelRegistry channels) {
            this.stub = BudgetLineReportingServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.BudgetLineReportingService"));
        }

        @Override
        public void send(Entry row) {
            stub.generateBudgetLineReport(GenerateBudgetLineReportRequest.newBuilder()
                    .setDetails(GenerateBudgetLineReportRequest.Details.newBuilder().setFormat(row.notes()))
                    .setReason(row.status())
                    .build());
        }
    }

    /** Sends rows to acme.performance.v1.ReviewQueryService. */
    static final class ReviewQueryHandoff implements Handoff {
        private final ReviewQueryServiceGrpc.ReviewQueryServiceBlockingStub stub;

        ReviewQueryHandoff(ChannelRegistry channels) {
            this.stub = ReviewQueryServiceGrpc.newBlockingStub(channels.lookup("acme.performance.v1.ReviewQueryService"));
        }

        @Override
        public void send(Entry row) {
            stub.browseReviews(BrowseReviewsRequest.newBuilder()
                    .setFilter(BrowseReviewsRequest.Filter.newBuilder().setOwnerId(row.status()))
                    .build());
        }
    }

    /** Passes rows to acme.assets.v1.DisposalReportingService. */
    static final class DisposalReportingHandoff implements Handoff {
        private final DisposalReportingServiceGrpc.DisposalReportingServiceBlockingStub stub;

        DisposalReportingHandoff(ChannelRegistry channels) {
            this.stub = DisposalReportingServiceGrpc.newBlockingStub(channels.lookup("acme.assets.v1.DisposalReportingService"));
        }

        @Override
        public void send(Entry row) {
            stub.listDisposalReports(ListDisposalReportsRequest.newBuilder()
                    .setFilter(ListDisposalReportsRequest.Filter.newBuilder().setRegion(row.notes()).setOwnerId(row.status()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = ReceiptQueryServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.ReceiptQueryService"));
        var reply = source.lookupReceipt(LookupReceiptRequest.newBuilder().setReceiptId("live-route-receipt-status").build());
        Entry row = new Entry(reply.getResult().getStatus(), reply.getReceipt().getNotes());
        dispatchRouteReceiptStatus("review-query", row, channels);
    }

    /** Hands a row to the handoff of its kind. */
    static void dispatchRouteReceiptStatus(String kind, Entry row, ChannelRegistry channels) {
        Handoff handoff = null;
        switch (kind) {
            case "access-policy-validation" -> handoff = new AccessPolicyValidationHandoff(channels);
            case "budget-line-reporting" -> handoff = new BudgetLineReportingHandoff(channels);
            case "review-query" -> handoff = new ReviewQueryHandoff(channels);
            case "disposal-reporting" -> handoff = new DisposalReportingHandoff(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        }
        handoff.send(row);
    }
}
