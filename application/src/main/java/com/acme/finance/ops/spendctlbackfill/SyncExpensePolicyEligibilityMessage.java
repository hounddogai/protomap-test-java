package com.acme.finance.ops.spendctlbackfill;

import com.acme.expenses.v1.CheckExpensePolicyEligibilityRequest;
import com.acme.expenses.v1.ExpensePolicyValidationServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.insurance.v1.CalculateClaimRequest;
import com.acme.insurance.v1.Claim;
import com.acme.insurance.v1.ClaimCalculationServiceGrpc;
import com.acme.payroll.v1.DeductionLifecycleServiceGrpc;
import com.acme.payroll.v1.ReinstateDeductionRequest;
import com.acme.procurement.v1.EscalateRfqRequest;
import com.acme.procurement.v1.RfqApprovalServiceGrpc;
import java.util.Map;

/** Reads acme.expenses.v1.ExpensePolicyValidationService/CheckExpensePolicyEligibility and hands what it keeps to the destination of its kind. */
final class SyncExpensePolicyEligibilityMessage {
    private SyncExpensePolicyEligibilityMessage() {}

    /** What the job keeps of each CheckExpensePolicyEligibility response. */
    record Row(String message, String description, String status) {}

    /** Where the job hands each entry. */
    interface Destination {
        void forward(Row entry);
    }

    /** Hands entries to acme.payroll.v1.DeductionLifecycleService. */
    static final class DeductionLifecycleDestination implements Destination {
        private final DeductionLifecycleServiceGrpc.DeductionLifecycleServiceBlockingStub stub;

        DeductionLifecycleDestination(ChannelRegistry channels) {
            this.stub = DeductionLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.payroll.v1.DeductionLifecycleService"));
        }

        @Override
        public void forward(Row entry) {
            stub.reinstateDeduction(ReinstateDeductionRequest.newBuilder()
                    .setDetails(ReinstateDeductionRequest.Details.newBuilder().setReasonCode(entry.status()))
                    .setReason(entry.message())
                    .build());
        }
    }

    /** Hands entries to acme.insurance.v1.ClaimCalculationService. */
    static final class ClaimCalculationDestination implements Destination {
        private final ClaimCalculationServiceGrpc.ClaimCalculationServiceBlockingStub stub;

        ClaimCalculationDestination(ChannelRegistry channels) {
            this.stub = ClaimCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.ClaimCalculationService"));
        }

        @Override
        public void forward(Row entry) {
            stub.calculateClaim(CalculateClaimRequest.newBuilder()
                    .setClaim(Claim.newBuilder().setClaimId(entry.status()))
                    .setReason(entry.description())
                    .setClaimId(entry.message())
                    .build());
        }
    }

    /** Passes entries to acme.procurement.v1.RfqApprovalService. */
    static final class RfqApprovalDestination implements Destination {
        private final RfqApprovalServiceGrpc.RfqApprovalServiceBlockingStub stub;

        RfqApprovalDestination(ChannelRegistry channels) {
            this.stub = RfqApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.procurement.v1.RfqApprovalService"));
        }

        @Override
        public void forward(Row entry) {
            stub.escalateRfq(EscalateRfqRequest.newBuilder().setReason(entry.description()).build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = ExpensePolicyValidationServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.ExpensePolicyValidationService"));
        var found = origin.checkExpensePolicyEligibility(CheckExpensePolicyEligibilityRequest.newBuilder().setExpensePolicyId("default-sync-expense-policy-eligibility-message").build());
        Row entry = new Row(
                found.getResult().getMessage(),
                Text.normalize(found.getExpensePolicy().getDescription()),
                found.getResult().getStatus());
        Map<String, Destination> registry = Map.of(
                "deduction-lifecycle", new DeductionLifecycleDestination(channels),
                "claim-calculation", new ClaimCalculationDestination(channels),
                "rfq-approval", new RfqApprovalDestination(channels));
        registry.get("rfq-approval").forward(entry);
    }
}
