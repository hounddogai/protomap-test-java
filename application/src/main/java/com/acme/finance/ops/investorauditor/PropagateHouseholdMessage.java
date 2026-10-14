package com.acme.finance.ops.investorauditor;

import com.acme.compliance.v1.ComplianceCase;
import com.acme.compliance.v1.ComplianceCaseValidationServiceGrpc;
import com.acme.compliance.v1.ExplainComplianceCaseDecisionRequest;
import com.acme.customers.v1.EstimateHouseholdRequest;
import com.acme.customers.v1.HouseholdCalculationServiceGrpc;
import com.acme.expenses.v1.ExpensePolicyCalculationServiceGrpc;
import com.acme.expenses.v1.ExplainExpensePolicyCalculationRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import java.util.Map;

/** Reads acme.customers.v1.HouseholdCalculationService/EstimateHousehold and hands what it keeps to the writer of its kind. */
final class PropagateHouseholdMessage {
    private PropagateHouseholdMessage() {}

    /** What the job keeps of each EstimateHousehold response. */
    record Snapshot(String message, String currencyCode, String parentId, String correlationId) {}

    /** Where the job hands each row. */
    interface Writer {
        void apply(Snapshot row);
    }

    /** Hands rows to acme.expenses.v1.ExpensePolicyCalculationService. */
    static final class ExpensePolicyCalculationWriter implements Writer {
        private final ExpensePolicyCalculationServiceGrpc.ExpensePolicyCalculationServiceBlockingStub stub;

        ExpensePolicyCalculationWriter(ChannelRegistry channels) {
            this.stub = ExpensePolicyCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.ExpensePolicyCalculationService"));
        }

        @Override
        public void apply(Snapshot row) {
            stub.explainExpensePolicyCalculation(ExplainExpensePolicyCalculationRequest.newBuilder()
                    .setDetails(ExplainExpensePolicyCalculationRequest.Details.newBuilder().setLocale(row.message()))
                    .build());
        }
    }

    /** Passes rows to acme.compliance.v1.ComplianceCaseValidationService. */
    static final class ComplianceCaseValidationWriter implements Writer {
        private final ComplianceCaseValidationServiceGrpc.ComplianceCaseValidationServiceBlockingStub stub;

        ComplianceCaseValidationWriter(ChannelRegistry channels) {
            this.stub = ComplianceCaseValidationServiceGrpc.newBlockingStub(channels.lookup("acme.compliance.v1.ComplianceCaseValidationService"));
        }

        @Override
        public void apply(Snapshot row) {
            stub.explainComplianceCaseDecision(ExplainComplianceCaseDecisionRequest.newBuilder()
                    .setComplianceCase(ComplianceCase.newBuilder().setComplianceCaseId(row.currencyCode()))
                    .setComplianceCaseId(row.parentId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = HouseholdCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.HouseholdCalculationService"));
        var got = source.estimateHousehold(EstimateHouseholdRequest.newBuilder().setHouseholdId("live-propagate-household-message").build());
        Snapshot row = new Snapshot(
                Text.normalize(got.getResult().getMessage()),
                got.getBreakdown().getCurrencyCode(),
                got.getHousehold().getParentId(),
                got.getResult().getCorrelationId());
        Map<String, Writer> registry = Map.of(
                "expense-policy-calculation", new ExpensePolicyCalculationWriter(channels),
                "compliance-case-validation", new ComplianceCaseValidationWriter(channels));
        Writer writer = registry.get(System.getenv("PROPAGATE_HOUSEHOLD_MESSAGE_TARGET"));
        if (writer == null) {
            return;
        }
        writer.apply(row);
    }
}
