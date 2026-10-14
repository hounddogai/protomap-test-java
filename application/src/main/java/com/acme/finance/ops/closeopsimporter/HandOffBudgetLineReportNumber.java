package com.acme.finance.ops.closeopsimporter;

import com.acme.audiences.v1.AudienceQueryServiceGrpc;
import com.acme.audiences.v1.PeekAudienceRequest;
import com.acme.budgeting.v1.BudgetLineReportingServiceGrpc;
import com.acme.budgeting.v1.FetchBudgetLineReportRequest;
import com.acme.budgeting.v1.ForecastWorkflowServiceGrpc;
import com.acme.budgeting.v1.InspectForecastWorkflowRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;

/** Reads acme.budgeting.v1.BudgetLineReportingService/FetchBudgetLineReport and hands what it keeps to the target of its kind. */
final class HandOffBudgetLineReportNumber {
    private HandOffBudgetLineReportNumber() {}

    /** What the job keeps of each FetchBudgetLineReport response. */
    record Fields(String number, String message, String budgetLineId) {}

    /** Where the job hands each snapshot. */
    interface Target {
        void deliver(Fields snapshot);
    }

    /** Hands snapshots to acme.budgeting.v1.ForecastWorkflowService. */
    static final class ForecastWorkflowTarget implements Target {
        private final ForecastWorkflowServiceGrpc.ForecastWorkflowServiceBlockingStub stub;

        ForecastWorkflowTarget(ChannelRegistry channels) {
            this.stub = ForecastWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.ForecastWorkflowService"));
        }

        @Override
        public void deliver(Fields snapshot) {
            stub.inspectForecastWorkflow(InspectForecastWorkflowRequest.newBuilder()
                    .setForecastId(snapshot.budgetLineId())
                    .build());
        }
    }

    /** Sends snapshots to acme.audiences.v1.AudienceQueryService. */
    static final class AudienceQueryTarget implements Target {
        private final AudienceQueryServiceGrpc.AudienceQueryServiceBlockingStub stub;

        AudienceQueryTarget(ChannelRegistry channels) {
            this.stub = AudienceQueryServiceGrpc.newBlockingStub(channels.lookup("acme.audiences.v1.AudienceQueryService"));
        }

        @Override
        public void deliver(Fields snapshot) {
            stub.peekAudience(PeekAudienceRequest.newBuilder().setAudienceId(snapshot.message()).build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = BudgetLineReportingServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.BudgetLineReportingService"));
        var reply = origin.fetchBudgetLineReport(FetchBudgetLineReportRequest.newBuilder().setBudgetLineId("main-hand-off-budget-line-report-number").build());
        Fields snapshot = new Fields(
                Text.normalize(reply.getBudgetLine().getNumber()),
                Text.normalize(reply.getResult().getMessage()),
                reply.getBudgetLine().getBudgetLineId());
        deliverHandOffBudgetLineReportNumber("forecast-workflow", snapshot, channels);
    }

    /** Hands a snapshot to the target of its kind. */
    static void deliverHandOffBudgetLineReportNumber(String kind, Fields snapshot, ChannelRegistry channels) {
        Target target = switch (kind) {
            case "forecast-workflow" -> new ForecastWorkflowTarget(channels);
            case "audience-query" -> new AudienceQueryTarget(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        };
        target.deliver(snapshot);
    }
}
