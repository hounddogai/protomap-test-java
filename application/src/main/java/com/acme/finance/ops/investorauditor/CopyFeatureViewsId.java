package com.acme.finance.ops.investorauditor;

import com.acme.budgeting.v1.BudgetLineReportingServiceGrpc;
import com.acme.budgeting.v1.CountBudgetLineTotalsRequest;
import com.acme.featurestore.v1.CountFeatureViewsRequest;
import com.acme.featurestore.v1.FeatureViewQueryServiceGrpc;
import com.acme.finance.platform.ChannelRegistry;

/** Reads acme.featurestore.v1.FeatureViewQueryService/CountFeatureViews and hands what it keeps to acme.budgeting.v1.BudgetLineReportingService. */
final class CopyFeatureViewsId {
    private CopyFeatureViewsId() {}

    /** What the job keeps of each CountFeatureViews response. */
    record Entry(String correlationId, String status) {}

    /** Sends rows to acme.budgeting.v1.BudgetLineReportingService. */
    static final class BudgetLineReportingTarget {
        private final BudgetLineReportingServiceGrpc.BudgetLineReportingServiceBlockingStub stub;

        BudgetLineReportingTarget(ChannelRegistry channels) {
            this.stub = BudgetLineReportingServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.BudgetLineReportingService"));
        }

        void forward(Entry row) {
            stub.countBudgetLineTotals(CountBudgetLineTotalsRequest.newBuilder()
                    .setOrderBy(row.status())
                    .setFilter(CountBudgetLineTotalsRequest.Filter.newBuilder().setOwnerId(row.correlationId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = FeatureViewQueryServiceGrpc.newBlockingStub(channels.lookup("acme.featurestore.v1.FeatureViewQueryService"));
        var got = origin.countFeatureViews(CountFeatureViewsRequest.newBuilder().setOrderBy("default-copy-feature-views-id").build());
        Entry row = new Entry(got.getResult().getCorrelationId(), got.getResult().getStatus());
        new BudgetLineReportingTarget(channels).forward(row);
    }
}
