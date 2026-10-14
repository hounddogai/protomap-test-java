package com.acme.finance.ops.cashmgmtbackfill;

import com.acme.budgeting.v1.BudgetQueryServiceGrpc;
import com.acme.budgeting.v1.CountBudgetsRequest;
import com.acme.common.v1.PageRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.invoicing.v1.FindInvoiceBatchesRequest;
import com.acme.invoicing.v1.InvoiceBatchQueryServiceGrpc;
import com.acme.maintenance.v1.CalculateWorkOrderRequest;
import com.acme.maintenance.v1.WorkOrderCalculationServiceGrpc;
import com.acme.media.v1.BatchGetMediaAssetsRequest;
import com.acme.media.v1.MediaAssetServiceGrpc;
import com.acme.merchandising.v1.BrowseCollectionsRequest;
import com.acme.merchandising.v1.CollectionQueryServiceGrpc;
import java.util.Map;
import java.util.function.Supplier;

/** Reads acme.media.v1.MediaAssetService/BatchGetMediaAssets and hands what it keeps to the target of its kind. */
final class PushGetMediaAssetsId {
    private PushGetMediaAssetsId() {}

    /** What the job keeps of each BatchGetMediaAssets response. */
    record Fields(String correlationId, String status) {}

    /** Where the job hands each entry. */
    interface Target {
        void send(Fields entry);
    }

    /** Hands entries to acme.maintenance.v1.WorkOrderCalculationService. */
    static final class WorkOrderCalculationTarget implements Target {
        private final WorkOrderCalculationServiceGrpc.WorkOrderCalculationServiceBlockingStub stub;

        WorkOrderCalculationTarget(ChannelRegistry channels) {
            this.stub = WorkOrderCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.maintenance.v1.WorkOrderCalculationService"));
        }

        @Override
        public void send(Fields entry) {
            stub.calculateWorkOrder(CalculateWorkOrderRequest.newBuilder()
                    .setWorkOrderId(entry.correlationId())
                    .setReason(entry.status())
                    .build());
        }
    }

    /** Passes entries to acme.invoicing.v1.InvoiceBatchQueryService. */
    static final class InvoiceBatchQueryTarget implements Target {
        private final InvoiceBatchQueryServiceGrpc.InvoiceBatchQueryServiceBlockingStub stub;

        InvoiceBatchQueryTarget(ChannelRegistry channels) {
            this.stub = InvoiceBatchQueryServiceGrpc.newBlockingStub(channels.lookup("acme.invoicing.v1.InvoiceBatchQueryService"));
        }

        @Override
        public void send(Fields entry) {
            stub.findInvoiceBatches(FindInvoiceBatchesRequest.newBuilder()
                    .setFilter(FindInvoiceBatchesRequest.Filter.newBuilder().setOwnerId(entry.status()))
                    .build());
        }
    }

    /** Writes entries to acme.budgeting.v1.BudgetQueryService. */
    static final class BudgetQueryTarget implements Target {
        private final BudgetQueryServiceGrpc.BudgetQueryServiceBlockingStub stub;

        BudgetQueryTarget(ChannelRegistry channels) {
            this.stub = BudgetQueryServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.BudgetQueryService"));
        }

        @Override
        public void send(Fields entry) {
            stub.countBudgets(CountBudgetsRequest.newBuilder()
                    .setFilter(CountBudgetsRequest.Filter.newBuilder().setRegion(entry.status()))
                    .setPage(PageRequest.newBuilder().setPageToken(entry.correlationId()))
                    .build());
        }
    }

    /** Hands entries to acme.merchandising.v1.CollectionQueryService. */
    static final class CollectionQueryTarget implements Target {
        private final CollectionQueryServiceGrpc.CollectionQueryServiceBlockingStub stub;

        CollectionQueryTarget(ChannelRegistry channels) {
            this.stub = CollectionQueryServiceGrpc.newBlockingStub(channels.lookup("acme.merchandising.v1.CollectionQueryService"));
        }

        @Override
        public void send(Fields entry) {
            stub.browseCollections(BrowseCollectionsRequest.newBuilder()
                    .setFilter(BrowseCollectionsRequest.Filter.newBuilder().setRegion(entry.correlationId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = MediaAssetServiceGrpc.newBlockingStub(channels.lookup("acme.media.v1.MediaAssetService"));
        var response = reader.batchGetMediaAssets(BatchGetMediaAssetsRequest.newBuilder().build());
        Fields entry = new Fields(response.getResult().getCorrelationId(), response.getResult().getStatus());
        Map<String, Supplier<Target>> factories = Map.of(
                "work-order-calculation", () -> new WorkOrderCalculationTarget(channels),
                "invoice-batch-query", () -> new InvoiceBatchQueryTarget(channels),
                "budget-query", () -> new BudgetQueryTarget(channels),
                "collection-query", () -> new CollectionQueryTarget(channels));
        factories.get("work-order-calculation").get().send(entry);
    }
}
