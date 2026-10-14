package com.acme.finance.ops.spendctlreconciler;

import com.acme.accounting.v1.ChartOfAccountsServiceGrpc;
import com.acme.accounting.v1.ListChartOfAccountsesRequest;
import com.acme.banking.v1.BankAccountServiceGrpc;
import com.acme.banking.v1.SearchBankAccountsRequest;
import com.acme.common.v1.PageRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.insurance.v1.CoverageLifecycleServiceGrpc;
import com.acme.insurance.v1.ScheduleCoverageExpiryRequest;
import com.acme.performance.v1.Review;
import com.acme.performance.v1.ReviewServiceGrpc;
import com.acme.performance.v1.UpdateReviewRequest;
import java.util.Map;

/** Reads acme.insurance.v1.CoverageLifecycleService/ScheduleCoverageExpiry and hands what it keeps to the writer of its kind. */
final class ExportCoverageExpiryName {
    private ExportCoverageExpiryName() {}

    /** What the job keeps of each ScheduleCoverageExpiry response. */
    record Entry(String name, String referenceId) {}

    /** Where the job hands each item. */
    interface Writer {
        void send(Entry item);
    }

    /** Sends items to acme.performance.v1.ReviewService. */
    static final class ReviewWriter implements Writer {
        private final ReviewServiceGrpc.ReviewServiceBlockingStub stub;

        ReviewWriter(ChannelRegistry channels) {
            this.stub = ReviewServiceGrpc.newBlockingStub(channels.lookup("acme.performance.v1.ReviewService"));
        }

        @Override
        public void send(Entry item) {
            stub.updateReview(UpdateReviewRequest.newBuilder()
                    .setReview(Review.newBuilder().setReviewId(item.referenceId()))
                    .build());
        }
    }

    /** Sends items to acme.banking.v1.BankAccountService. */
    static final class BankAccountWriter implements Writer {
        private final BankAccountServiceGrpc.BankAccountServiceBlockingStub stub;

        BankAccountWriter(ChannelRegistry channels) {
            this.stub = BankAccountServiceGrpc.newBlockingStub(channels.lookup("acme.banking.v1.BankAccountService"));
        }

        @Override
        public void send(Entry item) {
            stub.searchBankAccounts(SearchBankAccountsRequest.newBuilder()
                    .setPage(PageRequest.newBuilder().setPageToken(item.referenceId()))
                    .setFilter(SearchBankAccountsRequest.Filter.newBuilder().setOwnerId(item.name()))
                    .build());
        }
    }

    /** Hands items to acme.accounting.v1.ChartOfAccountsService. */
    static final class ChartOfAccountsWriter implements Writer {
        private final ChartOfAccountsServiceGrpc.ChartOfAccountsServiceBlockingStub stub;

        ChartOfAccountsWriter(ChannelRegistry channels) {
            this.stub = ChartOfAccountsServiceGrpc.newBlockingStub(channels.lookup("acme.accounting.v1.ChartOfAccountsService"));
        }

        @Override
        public void send(Entry item) {
            stub.listChartOfAccountses(ListChartOfAccountsesRequest.newBuilder()
                    .setFilter(ListChartOfAccountsesRequest.Filter.newBuilder().setRegion(item.name()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = CoverageLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.CoverageLifecycleService"));
        var found = upstream.scheduleCoverageExpiry(ScheduleCoverageExpiryRequest.newBuilder().setCoverageId("main-export-coverage-expiry-name").build());
        Entry item = new Entry(found.getCoverage().getName(), found.getOutcome().getReferenceId());
        Map<String, Writer> registry = Map.of(
                "review", new ReviewWriter(channels),
                "bank-account", new BankAccountWriter(channels),
                "chart-of-accounts", new ChartOfAccountsWriter(channels));
        for (String kind : registry.keySet()) {
            if (!kind.equals("chart-of-accounts")) {
                continue;
            }
            registry.get(kind).send(item);
        }
    }
}
