package com.acme.finance.ops.spendctlreconciler;

import com.acme.billing.v1.CreditNoteLifecycleServiceGrpc;
import com.acme.billing.v1.ExpireCreditNoteRequest;
import com.acme.budgeting.v1.CompareVarianceOptionsRequest;
import com.acme.budgeting.v1.FetchForecastReportRequest;
import com.acme.budgeting.v1.ForecastReportingServiceGrpc;
import com.acme.budgeting.v1.Variance;
import com.acme.budgeting.v1.VarianceCalculationServiceGrpc;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.search.v1.PreviewSearchIndexRequest;
import com.acme.search.v1.SearchIndexValidationServiceGrpc;

/** Reads acme.search.v1.SearchIndexValidationService/PreviewSearchIndex and hands what it keeps to the handoff of its kind. */
final class RouteSearchIndexStatus {
    private RouteSearchIndexStatus() {}

    /** What the job keeps of each PreviewSearchIndex response. */
    record Fields(String status, String referenceId, String searchIndexId) {}

    /** Where the job hands each item. */
    interface Handoff {
        void forward(Fields item);
    }

    /** Sends items to acme.budgeting.v1.ForecastReportingService. */
    static final class ForecastReportingHandoff implements Handoff {
        private final ForecastReportingServiceGrpc.ForecastReportingServiceBlockingStub stub;

        ForecastReportingHandoff(ChannelRegistry channels) {
            this.stub = ForecastReportingServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.ForecastReportingService"));
        }

        @Override
        public void forward(Fields item) {
            stub.fetchForecastReport(FetchForecastReportRequest.newBuilder()
                    .setForecastId(item.searchIndexId())
                    .build());
        }
    }

    /** Passes items to acme.budgeting.v1.VarianceCalculationService. */
    static final class VarianceCalculationHandoff implements Handoff {
        private final VarianceCalculationServiceGrpc.VarianceCalculationServiceBlockingStub stub;

        VarianceCalculationHandoff(ChannelRegistry channels) {
            this.stub = VarianceCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.VarianceCalculationService"));
        }

        @Override
        public void forward(Fields item) {
            stub.compareVarianceOptions(CompareVarianceOptionsRequest.newBuilder()
                    .setVariance(Variance.newBuilder().setSubject(item.searchIndexId()))
                    .setVarianceId(item.referenceId())
                    .build());
        }
    }

    /** Sends items to acme.billing.v1.CreditNoteLifecycleService. */
    static final class CreditNoteLifecycleHandoff implements Handoff {
        private final CreditNoteLifecycleServiceGrpc.CreditNoteLifecycleServiceBlockingStub stub;

        CreditNoteLifecycleHandoff(ChannelRegistry channels) {
            this.stub = CreditNoteLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.CreditNoteLifecycleService"));
        }

        @Override
        public void forward(Fields item) {
            stub.expireCreditNote(ExpireCreditNoteRequest.newBuilder()
                    .setDetails(ExpireCreditNoteRequest.Details.newBuilder().setReasonCode(item.status()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = SearchIndexValidationServiceGrpc.newBlockingStub(channels.lookup("acme.search.v1.SearchIndexValidationService"));
        var found = source.previewSearchIndex(PreviewSearchIndexRequest.newBuilder().setReason("default-route-search-index-status").build());
        Fields item = new Fields(
                found.getResult().getStatus(),
                found.getOutcome().getReferenceId(),
                found.getSearchIndex().getSearchIndexId());
        Handoff[] chain = {
            new ForecastReportingHandoff(channels),
            new VarianceCalculationHandoff(channels),
            new CreditNoteLifecycleHandoff(channels)
        };
        chain[0].forward(item);
    }
}
