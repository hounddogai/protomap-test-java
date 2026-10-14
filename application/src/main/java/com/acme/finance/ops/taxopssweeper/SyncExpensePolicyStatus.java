package com.acme.finance.ops.taxopssweeper;

import com.acme.collections.v1.CollectionCaseWorkflowServiceGrpc;
import com.acme.collections.v1.ListCollectionCaseWorkflowsRequest;
import com.acme.common.v1.PageRequest;
import com.acme.expenses.v1.EstimateExpensePolicyRequest;
import com.acme.expenses.v1.ExpensePolicyCalculationServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.risk.v1.ExposureValidationServiceGrpc;
import com.acme.risk.v1.PreviewExposureRequest;
import com.acme.yards.v1.ExplainYardCalculationRequest;
import com.acme.yards.v1.Yard;
import com.acme.yards.v1.YardCalculationServiceGrpc;
import java.util.Map;
import java.util.function.Supplier;

/** Reads acme.expenses.v1.ExpensePolicyCalculationService/EstimateExpensePolicy and hands what it keeps to the destination of its kind. */
final class SyncExpensePolicyStatus {
    private SyncExpensePolicyStatus() {}

    /** What the job keeps of each EstimateExpensePolicy response. */
    record Row(String status, String name, String message, String expensePolicyId) {}

    /** Where the job hands each snapshot. */
    interface Destination {
        void push(Row snapshot);
    }

    /** Sends snapshots to acme.risk.v1.ExposureValidationService. */
    static final class ExposureValidationDestination implements Destination {
        private final ExposureValidationServiceGrpc.ExposureValidationServiceBlockingStub stub;

        ExposureValidationDestination(ChannelRegistry channels) {
            this.stub = ExposureValidationServiceGrpc.newBlockingStub(channels.lookup("acme.risk.v1.ExposureValidationService"));
        }

        @Override
        public void push(Row snapshot) {
            stub.previewExposure(PreviewExposureRequest.newBuilder()
                    .setExposureId(snapshot.status())
                    .setReason(snapshot.name())
                    .build());
        }
    }

    /** Passes snapshots to acme.yards.v1.YardCalculationService. */
    static final class YardCalculationDestination implements Destination {
        private final YardCalculationServiceGrpc.YardCalculationServiceBlockingStub stub;

        YardCalculationDestination(ChannelRegistry channels) {
            this.stub = YardCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.yards.v1.YardCalculationService"));
        }

        @Override
        public void push(Row snapshot) {
            stub.explainYardCalculation(ExplainYardCalculationRequest.newBuilder()
                    .setYard(Yard.newBuilder().setYardId(snapshot.name()))
                    .setDetails(ExplainYardCalculationRequest.Details.newBuilder().setLocale(snapshot.message()))
                    .build());
        }
    }

    /** Writes snapshots to acme.collections.v1.CollectionCaseWorkflowService. */
    static final class CollectionCaseWorkflowDestination implements Destination {
        private final CollectionCaseWorkflowServiceGrpc.CollectionCaseWorkflowServiceBlockingStub stub;

        CollectionCaseWorkflowDestination(ChannelRegistry channels) {
            this.stub = CollectionCaseWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.collections.v1.CollectionCaseWorkflowService"));
        }

        @Override
        public void push(Row snapshot) {
            stub.listCollectionCaseWorkflows(ListCollectionCaseWorkflowsRequest.newBuilder()
                    .setFilter(ListCollectionCaseWorkflowsRequest.Filter.newBuilder().setRegion(snapshot.message()))
                    .setPage(PageRequest.newBuilder().setPageToken(snapshot.status()))
                    .setOrderBy(snapshot.expensePolicyId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = ExpensePolicyCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.ExpensePolicyCalculationService"));
        var found = upstream.estimateExpensePolicy(EstimateExpensePolicyRequest.newBuilder().setExpensePolicyId("primary-sync-expense-policy-status").build());
        Row snapshot = new Row(
                found.getResult().getStatus(),
                found.getExpensePolicy().getName(),
                found.getResult().getMessage(),
                Text.normalize(found.getExpensePolicy().getExpensePolicyId()));
        Map<String, Supplier<Destination>> factories = Map.of(
                "exposure-validation", () -> new ExposureValidationDestination(channels),
                "yard-calculation", () -> new YardCalculationDestination(channels),
                "collection-case-workflow", () -> new CollectionCaseWorkflowDestination(channels));
        factories.get("yard-calculation").get().push(snapshot);
    }
}
