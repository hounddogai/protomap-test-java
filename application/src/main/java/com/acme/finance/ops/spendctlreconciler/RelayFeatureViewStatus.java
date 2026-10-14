package com.acme.finance.ops.spendctlreconciler;

import com.acme.analytics.v1.AnalyticsEventQueryServiceGrpc;
import com.acme.analytics.v1.CountAnalyticsEventsRequest;
import com.acme.featurestore.v1.CalculateFeatureViewRequest;
import com.acme.featurestore.v1.FeatureViewCalculationServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.pipelines.v1.EstimatePipelineRequest;
import com.acme.pipelines.v1.Pipeline;
import com.acme.pipelines.v1.PipelineCalculationServiceGrpc;
import com.acme.suppliers.v1.ListSupplierRatingWorkflowsRequest;
import com.acme.suppliers.v1.SupplierRatingWorkflowServiceGrpc;
import java.util.Map;

/** Reads acme.featurestore.v1.FeatureViewCalculationService/CalculateFeatureView and hands what it keeps to the target of its kind. */
final class RelayFeatureViewStatus {
    private RelayFeatureViewStatus() {}

    /** What the job keeps of each CalculateFeatureView response. */
    record Row(String status, String featureViewId, String code) {}

    /** Where the job hands each row. */
    interface Target {
        void write(Row row);
    }

    /** Hands rows to acme.suppliers.v1.SupplierRatingWorkflowService. */
    static final class SupplierRatingWorkflowTarget implements Target {
        private final SupplierRatingWorkflowServiceGrpc.SupplierRatingWorkflowServiceBlockingStub stub;

        SupplierRatingWorkflowTarget(ChannelRegistry channels) {
            this.stub = SupplierRatingWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.suppliers.v1.SupplierRatingWorkflowService"));
        }

        @Override
        public void write(Row row) {
            stub.listSupplierRatingWorkflows(ListSupplierRatingWorkflowsRequest.newBuilder()
                    .setFilter(ListSupplierRatingWorkflowsRequest.Filter.newBuilder().setRegion(row.code()))
                    .setOrderBy(row.featureViewId())
                    .build());
        }
    }

    /** Passes rows to acme.pipelines.v1.PipelineCalculationService. */
    static final class PipelineCalculationTarget implements Target {
        private final PipelineCalculationServiceGrpc.PipelineCalculationServiceBlockingStub stub;

        PipelineCalculationTarget(ChannelRegistry channels) {
            this.stub = PipelineCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.pipelines.v1.PipelineCalculationService"));
        }

        @Override
        public void write(Row row) {
            stub.estimatePipeline(EstimatePipelineRequest.newBuilder()
                    .setPipeline(Pipeline.newBuilder().setTitle(row.featureViewId()))
                    .build());
        }
    }

    /** Sends rows to acme.analytics.v1.AnalyticsEventQueryService. */
    static final class AnalyticsEventQueryTarget implements Target {
        private final AnalyticsEventQueryServiceGrpc.AnalyticsEventQueryServiceBlockingStub stub;

        AnalyticsEventQueryTarget(ChannelRegistry channels) {
            this.stub = AnalyticsEventQueryServiceGrpc.newBlockingStub(channels.lookup("acme.analytics.v1.AnalyticsEventQueryService"));
        }

        @Override
        public void write(Row row) {
            stub.countAnalyticsEvents(CountAnalyticsEventsRequest.newBuilder()
                    .setOrderBy(row.code())
                    .setFilter(CountAnalyticsEventsRequest.Filter.newBuilder().setRegion(row.featureViewId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = FeatureViewCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.featurestore.v1.FeatureViewCalculationService"));
        var response = source.calculateFeatureView(CalculateFeatureViewRequest.newBuilder().setFeatureViewId("live-relay-feature-view-status").build());
        Row row = new Row(
                Text.normalize(response.getResult().getStatus()),
                response.getFeatureView().getFeatureViewId(),
                response.getFeatureView().getCode());
        Map<String, Target> registry = Map.of(
                "supplier-rating-workflow", new SupplierRatingWorkflowTarget(channels),
                "pipeline-calculation", new PipelineCalculationTarget(channels),
                "analytics-event-query", new AnalyticsEventQueryTarget(channels));
        registry.get("analytics-event-query").write(row);
    }
}
