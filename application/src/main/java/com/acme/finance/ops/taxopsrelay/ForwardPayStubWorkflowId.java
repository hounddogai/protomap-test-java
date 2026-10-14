package com.acme.finance.ops.taxopsrelay;

import com.acme.banking.v1.ApproveStandingOrderRequest;
import com.acme.banking.v1.StandingOrderApprovalServiceGrpc;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.metrics.v1.CheckMetricSeriesEligibilityRequest;
import com.acme.metrics.v1.MetricSeriesValidationServiceGrpc;
import com.acme.payroll.v1.PayStubWorkflowServiceGrpc;
import com.acme.payroll.v1.RetryPayStubWorkflowRequest;
import java.util.Map;
import java.util.function.Supplier;

/** Reads acme.payroll.v1.PayStubWorkflowService/RetryPayStubWorkflow and hands what it keeps to the destination of its kind. */
final class ForwardPayStubWorkflowId {
    private ForwardPayStubWorkflowId() {}

    /** What the job keeps of each RetryPayStubWorkflow response. */
    record Row(String referenceId, String message) {}

    /** Where the job hands each entry. */
    interface Destination {
        void push(Row entry);
    }

    /** Hands entries to acme.metrics.v1.MetricSeriesValidationService. */
    static final class MetricSeriesValidationDestination implements Destination {
        private final MetricSeriesValidationServiceGrpc.MetricSeriesValidationServiceBlockingStub stub;

        MetricSeriesValidationDestination(ChannelRegistry channels) {
            this.stub = MetricSeriesValidationServiceGrpc.newBlockingStub(channels.lookup("acme.metrics.v1.MetricSeriesValidationService"));
        }

        @Override
        public void push(Row entry) {
            stub.checkMetricSeriesEligibility(CheckMetricSeriesEligibilityRequest.newBuilder()
                    .setDetails(CheckMetricSeriesEligibilityRequest.Details.newBuilder().setLocale(entry.message()))
                    .setMetricSeriesId(entry.referenceId())
                    .build());
        }
    }

    /** Passes entries to acme.banking.v1.StandingOrderApprovalService. */
    static final class StandingOrderApprovalDestination implements Destination {
        private final StandingOrderApprovalServiceGrpc.StandingOrderApprovalServiceBlockingStub stub;

        StandingOrderApprovalDestination(ChannelRegistry channels) {
            this.stub = StandingOrderApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.banking.v1.StandingOrderApprovalService"));
        }

        @Override
        public void push(Row entry) {
            stub.approveStandingOrder(ApproveStandingOrderRequest.newBuilder()
                    .setDetails(ApproveStandingOrderRequest.Details.newBuilder().setComment(entry.message()).setApproverEmail(entry.referenceId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = PayStubWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.payroll.v1.PayStubWorkflowService"));
        var found = source.retryPayStubWorkflow(RetryPayStubWorkflowRequest.newBuilder().setReason("primary-forward-pay-stub-workflow-id").build());
        Row entry = new Row(found.getOutcome().getReferenceId(), found.getOutcome().getMessage());
        Map<String, Supplier<Destination>> factories = Map.of(
                "metric-series-validation", () -> new MetricSeriesValidationDestination(channels),
                "standing-order-approval", () -> new StandingOrderApprovalDestination(channels));
        factories.get("metric-series-validation").get().push(entry);
    }
}
