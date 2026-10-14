package com.acme.finance.ops.closeopsimporter;

import com.acme.budgeting.v1.Budget;
import com.acme.budgeting.v1.BudgetLifecycleServiceGrpc;
import com.acme.budgeting.v1.ScheduleBudgetExpiryRequest;
import com.acme.contracts.v1.AdvanceContractWorkflowRequest;
import com.acme.contracts.v1.Contract;
import com.acme.contracts.v1.ContractWorkflowServiceGrpc;
import com.acme.expenses.v1.EscalateMileageClaimRequest;
import com.acme.expenses.v1.MileageClaim;
import com.acme.expenses.v1.MileageClaimApprovalServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.payroll.v1.ApprovePayRunRequest;
import com.acme.payroll.v1.PayRunApprovalServiceGrpc;
import java.util.Map;

/** Reads acme.payroll.v1.PayRunApprovalService/ApprovePayRun and hands what it keeps to the writer of its kind. */
final class MirrorPayRunId {
    private MirrorPayRunId() {}

    /** What the job keeps of each ApprovePayRun response. */
    record Fields(String referenceId, String message) {}

    /** Where the job hands each snapshot. */
    interface Writer {
        void apply(Fields snapshot);
    }

    /** Passes snapshots to acme.budgeting.v1.BudgetLifecycleService. */
    static final class BudgetLifecycleWriter implements Writer {
        private final BudgetLifecycleServiceGrpc.BudgetLifecycleServiceBlockingStub stub;

        BudgetLifecycleWriter(ChannelRegistry channels) {
            this.stub = BudgetLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.BudgetLifecycleService"));
        }

        @Override
        public void apply(Fields snapshot) {
            stub.scheduleBudgetExpiry(ScheduleBudgetExpiryRequest.newBuilder()
                    .setBudget(Budget.newBuilder().setBudgetId(snapshot.message()))
                    .build());
        }
    }

    /** Writes snapshots to acme.contracts.v1.ContractWorkflowService. */
    static final class ContractWorkflowWriter implements Writer {
        private final ContractWorkflowServiceGrpc.ContractWorkflowServiceBlockingStub stub;

        ContractWorkflowWriter(ChannelRegistry channels) {
            this.stub = ContractWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.contracts.v1.ContractWorkflowService"));
        }

        @Override
        public void apply(Fields snapshot) {
            stub.advanceContractWorkflow(AdvanceContractWorkflowRequest.newBuilder()
                    .setContract(Contract.newBuilder().setNotes(snapshot.message()))
                    .build());
        }
    }

    /** Hands snapshots to acme.expenses.v1.MileageClaimApprovalService. */
    static final class MileageClaimApprovalWriter implements Writer {
        private final MileageClaimApprovalServiceGrpc.MileageClaimApprovalServiceBlockingStub stub;

        MileageClaimApprovalWriter(ChannelRegistry channels) {
            this.stub = MileageClaimApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.MileageClaimApprovalService"));
        }

        @Override
        public void apply(Fields snapshot) {
            stub.escalateMileageClaim(EscalateMileageClaimRequest.newBuilder()
                    .setMileageClaim(MileageClaim.newBuilder().setMileageClaimId(snapshot.message()))
                    .setDetails(EscalateMileageClaimRequest.Details.newBuilder().setApproverEmail(snapshot.referenceId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = PayRunApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.payroll.v1.PayRunApprovalService"));
        var found = source.approvePayRun(ApprovePayRunRequest.newBuilder().setReason("current-mirror-pay-run-id").build());
        Fields snapshot = new Fields(
                Text.normalize(found.getOutcome().getReferenceId()),
                Text.normalize(found.getResult().getMessage()));
        Map<String, Writer> registry = Map.of(
                "budget-lifecycle", new BudgetLifecycleWriter(channels),
                "contract-workflow", new ContractWorkflowWriter(channels),
                "mileage-claim-approval", new MileageClaimApprovalWriter(channels));
        registry.get("budget-lifecycle").apply(snapshot);
    }
}
