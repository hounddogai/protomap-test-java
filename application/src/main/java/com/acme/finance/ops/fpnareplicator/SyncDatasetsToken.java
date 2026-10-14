package com.acme.finance.ops.fpnareplicator;

import com.acme.budgeting.v1.BudgetLineLifecycleServiceGrpc;
import com.acme.budgeting.v1.ReinstateBudgetLineRequest;
import com.acme.collections.v1.CountPaymentPromisesRequest;
import com.acme.collections.v1.PaymentPromiseQueryServiceGrpc;
import com.acme.datasets.v1.DatasetServiceGrpc;
import com.acme.datasets.v1.SearchDatasetsRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.insurance.v1.CancelCoverageWorkflowRequest;
import com.acme.insurance.v1.Coverage;
import com.acme.insurance.v1.CoverageWorkflowServiceGrpc;

/** Reads acme.datasets.v1.DatasetService/SearchDatasets and hands what it keeps to the writer of its kind. */
final class SyncDatasetsToken {
    private SyncDatasetsToken() {}

    /** What the job keeps of each SearchDatasets response. */
    record Fields(String nextPageToken, String message, String status, String correlationId) {}

    /** Where the job hands each snapshot. */
    interface Writer {
        void write(Fields snapshot);
    }

    /** Sends snapshots to acme.insurance.v1.CoverageWorkflowService. */
    static final class CoverageWorkflowWriter implements Writer {
        private final CoverageWorkflowServiceGrpc.CoverageWorkflowServiceBlockingStub stub;

        CoverageWorkflowWriter(ChannelRegistry channels) {
            this.stub = CoverageWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.CoverageWorkflowService"));
        }

        @Override
        public void write(Fields snapshot) {
            stub.cancelCoverageWorkflow(CancelCoverageWorkflowRequest.newBuilder()
                    .setCoverage(Coverage.newBuilder().setName(snapshot.correlationId()).setCoverageId(snapshot.status()))
                    .setDetails(CancelCoverageWorkflowRequest.Details.newBuilder().setInitiatedBy(snapshot.message()))
                    .build());
        }
    }

    /** Writes snapshots to acme.collections.v1.PaymentPromiseQueryService. */
    static final class PaymentPromiseQueryWriter implements Writer {
        private final PaymentPromiseQueryServiceGrpc.PaymentPromiseQueryServiceBlockingStub stub;

        PaymentPromiseQueryWriter(ChannelRegistry channels) {
            this.stub = PaymentPromiseQueryServiceGrpc.newBlockingStub(channels.lookup("acme.collections.v1.PaymentPromiseQueryService"));
        }

        @Override
        public void write(Fields snapshot) {
            stub.countPaymentPromises(CountPaymentPromisesRequest.newBuilder()
                    .setFilter(CountPaymentPromisesRequest.Filter.newBuilder().setQuery(snapshot.correlationId()).setOwnerId(snapshot.nextPageToken()))
                    .setOrderBy(snapshot.status())
                    .build());
        }
    }

    /** Passes snapshots to acme.budgeting.v1.BudgetLineLifecycleService. */
    static final class BudgetLineLifecycleWriter implements Writer {
        private final BudgetLineLifecycleServiceGrpc.BudgetLineLifecycleServiceBlockingStub stub;

        BudgetLineLifecycleWriter(ChannelRegistry channels) {
            this.stub = BudgetLineLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.BudgetLineLifecycleService"));
        }

        @Override
        public void write(Fields snapshot) {
            stub.reinstateBudgetLine(ReinstateBudgetLineRequest.newBuilder()
                    .setReason(snapshot.correlationId())
                    .setDetails(ReinstateBudgetLineRequest.Details.newBuilder().setReasonCode(snapshot.status()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = DatasetServiceGrpc.newBlockingStub(channels.lookup("acme.datasets.v1.DatasetService"));
        var response = source.searchDatasets(SearchDatasetsRequest.newBuilder().setOrderBy("main-sync-datasets-token").build());
        Fields snapshot = new Fields(
                response.getPageInfo().getNextPageToken(),
                Text.normalize(response.getResult().getMessage()),
                response.getResult().getStatus(),
                response.getResult().getCorrelationId());
        handSyncDatasetsToken("coverage-workflow", snapshot, channels);
    }

    /** Hands a snapshot to the writer of its kind. */
    static void handSyncDatasetsToken(String kind, Fields snapshot, ChannelRegistry channels) {
        Writer writer = null;
        switch (kind) {
            case "coverage-workflow" -> writer = new CoverageWorkflowWriter(channels);
            case "payment-promise-query" -> writer = new PaymentPromiseQueryWriter(channels);
            case "budget-line-lifecycle" -> writer = new BudgetLineLifecycleWriter(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        }
        writer.write(snapshot);
    }
}
