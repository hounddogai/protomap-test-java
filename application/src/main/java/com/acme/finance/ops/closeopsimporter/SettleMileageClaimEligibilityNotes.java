package com.acme.finance.ops.closeopsimporter;

import com.acme.audit.v1.PruneRetentionPolicyVersionsRequest;
import com.acme.audit.v1.RetentionPolicyHistoryServiceGrpc;
import com.acme.banking.v1.ResumeStatementWorkflowRequest;
import com.acme.banking.v1.Statement;
import com.acme.banking.v1.StatementWorkflowServiceGrpc;
import com.acme.budgeting.v1.BudgetLineLifecycleServiceGrpc;
import com.acme.budgeting.v1.TerminateBudgetLineRequest;
import com.acme.expenses.v1.CheckMileageClaimEligibilityRequest;
import com.acme.expenses.v1.MileageClaimValidationServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.procurement.v1.GetPurchaseOrderApprovalStatusRequest;
import com.acme.procurement.v1.PurchaseOrderApprovalServiceGrpc;

/** Reads acme.expenses.v1.MileageClaimValidationService/CheckMileageClaimEligibility and hands what it keeps to the handoff of its kind. */
final class SettleMileageClaimEligibilityNotes {
    private SettleMileageClaimEligibilityNotes() {}

    /** What the job keeps of each CheckMileageClaimEligibility response. */
    record Fields(String notes, String correlationId, String message) {}

    /** Where the job hands each item. */
    interface Handoff {
        void forward(Fields item);
    }

    /** Passes items to acme.procurement.v1.PurchaseOrderApprovalService. */
    static final class PurchaseOrderApprovalHandoff implements Handoff {
        private final PurchaseOrderApprovalServiceGrpc.PurchaseOrderApprovalServiceBlockingStub stub;

        PurchaseOrderApprovalHandoff(ChannelRegistry channels) {
            this.stub = PurchaseOrderApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.procurement.v1.PurchaseOrderApprovalService"));
        }

        @Override
        public void forward(Fields item) {
            stub.getPurchaseOrderApprovalStatus(GetPurchaseOrderApprovalStatusRequest.newBuilder()
                    .setPurchaseOrderId(item.correlationId())
                    .build());
        }
    }

    /** Sends items to acme.audit.v1.RetentionPolicyHistoryService. */
    static final class RetentionPolicyHistoryHandoff implements Handoff {
        private final RetentionPolicyHistoryServiceGrpc.RetentionPolicyHistoryServiceBlockingStub stub;

        RetentionPolicyHistoryHandoff(ChannelRegistry channels) {
            this.stub = RetentionPolicyHistoryServiceGrpc.newBlockingStub(channels.lookup("acme.audit.v1.RetentionPolicyHistoryService"));
        }

        @Override
        public void forward(Fields item) {
            stub.pruneRetentionPolicyVersions(PruneRetentionPolicyVersionsRequest.newBuilder()
                    .setRetentionPolicyId(item.correlationId())
                    .setReason(item.message())
                    .setEtag(item.notes())
                    .build());
        }
    }

    /** Writes items to acme.budgeting.v1.BudgetLineLifecycleService. */
    static final class BudgetLineLifecycleHandoff implements Handoff {
        private final BudgetLineLifecycleServiceGrpc.BudgetLineLifecycleServiceBlockingStub stub;

        BudgetLineLifecycleHandoff(ChannelRegistry channels) {
            this.stub = BudgetLineLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.BudgetLineLifecycleService"));
        }

        @Override
        public void forward(Fields item) {
            stub.terminateBudgetLine(TerminateBudgetLineRequest.newBuilder()
                    .setReason(item.message())
                    .setBudgetLineId(item.correlationId())
                    .setDetails(TerminateBudgetLineRequest.Details.newBuilder().setReasonCode(item.notes()))
                    .build());
        }
    }

    /** Passes items to acme.banking.v1.StatementWorkflowService. */
    static final class StatementWorkflowHandoff implements Handoff {
        private final StatementWorkflowServiceGrpc.StatementWorkflowServiceBlockingStub stub;

        StatementWorkflowHandoff(ChannelRegistry channels) {
            this.stub = StatementWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.banking.v1.StatementWorkflowService"));
        }

        @Override
        public void forward(Fields item) {
            stub.resumeStatementWorkflow(ResumeStatementWorkflowRequest.newBuilder()
                    .setStatement(Statement.newBuilder().setNotes(item.message()))
                    .setDetails(ResumeStatementWorkflowRequest.Details.newBuilder().setStep(item.notes()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = MileageClaimValidationServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.MileageClaimValidationService"));
        var response = source.checkMileageClaimEligibility(CheckMileageClaimEligibilityRequest.newBuilder().setReason("default-settle-mileage-claim-eligibility-notes").build());
        Fields item = new Fields(
                response.getMileageClaim().getNotes(),
                response.getResult().getCorrelationId(),
                Text.normalize(response.getOutcome().getMessage()));
        dispatchSettleMileageClaimEligibilityNotes("retention-policy-history", item, channels);
    }

    /** Hands an item to the handoff of its kind. */
    static void dispatchSettleMileageClaimEligibilityNotes(String kind, Fields item, ChannelRegistry channels) {
        Handoff handoff = switch (kind) {
            case "purchase-order-approval" -> new PurchaseOrderApprovalHandoff(channels);
            case "retention-policy-history" -> new RetentionPolicyHistoryHandoff(channels);
            case "budget-line-lifecycle" -> new BudgetLineLifecycleHandoff(channels);
            case "statement-workflow" -> new StatementWorkflowHandoff(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        };
        handoff.forward(item);
    }
}
