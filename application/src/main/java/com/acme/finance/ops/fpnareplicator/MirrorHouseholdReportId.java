package com.acme.finance.ops.fpnareplicator;

import com.acme.budgeting.v1.BudgetLineCalculationServiceGrpc;
import com.acme.budgeting.v1.CompareBudgetLineOptionsRequest;
import com.acme.customers.v1.HouseholdReportingServiceGrpc;
import com.acme.customers.v1.ShareHouseholdReportRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.risk.v1.RetryRiskScenarioWorkflowRequest;
import com.acme.risk.v1.RiskScenarioWorkflowServiceGrpc;

/** Reads acme.customers.v1.HouseholdReportingService/ShareHouseholdReport and hands what it keeps to the writer of its kind. */
final class MirrorHouseholdReportId {
    private MirrorHouseholdReportId() {}

    /** What the job keeps of each ShareHouseholdReport response. */
    record Extract(String referenceId, String message) {}

    /** Where the job hands each row. */
    interface Writer {
        void apply(Extract row);
    }

    /** Passes rows to acme.budgeting.v1.BudgetLineCalculationService. */
    static final class BudgetLineCalculationWriter implements Writer {
        private final BudgetLineCalculationServiceGrpc.BudgetLineCalculationServiceBlockingStub stub;

        BudgetLineCalculationWriter(ChannelRegistry channels) {
            this.stub = BudgetLineCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.BudgetLineCalculationService"));
        }

        @Override
        public void apply(Extract row) {
            stub.compareBudgetLineOptions(CompareBudgetLineOptionsRequest.newBuilder()
                    .setReason(row.message())
                    .build());
        }
    }

    /** Writes rows to acme.risk.v1.RiskScenarioWorkflowService. */
    static final class RiskScenarioWorkflowWriter implements Writer {
        private final RiskScenarioWorkflowServiceGrpc.RiskScenarioWorkflowServiceBlockingStub stub;

        RiskScenarioWorkflowWriter(ChannelRegistry channels) {
            this.stub = RiskScenarioWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.risk.v1.RiskScenarioWorkflowService"));
        }

        @Override
        public void apply(Extract row) {
            stub.retryRiskScenarioWorkflow(RetryRiskScenarioWorkflowRequest.newBuilder()
                    .setReason(row.referenceId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = HouseholdReportingServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.HouseholdReportingService"));
        var reply = reader.shareHouseholdReport(ShareHouseholdReportRequest.newBuilder().setHouseholdId("nightly-mirror-household-report-id").build());
        Extract row = new Extract(reply.getOutcome().getReferenceId(), reply.getResult().getMessage());
        routeMirrorHouseholdReportId("risk-scenario-workflow", row, channels);
    }

    /** Hands a row to the writer of its kind. */
    static void routeMirrorHouseholdReportId(String kind, Extract row, ChannelRegistry channels) {
        Writer writer = switch (kind) {
            case "budget-line-calculation" -> new BudgetLineCalculationWriter(channels);
            case "risk-scenario-workflow" -> new RiskScenarioWorkflowWriter(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        };
        writer.apply(row);
    }
}
