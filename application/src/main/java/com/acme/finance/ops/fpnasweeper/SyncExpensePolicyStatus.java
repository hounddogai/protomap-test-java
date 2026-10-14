package com.acme.finance.ops.fpnasweeper;

import com.acme.accounting.v1.DelegateReconciliationApprovalRequest;
import com.acme.accounting.v1.Reconciliation;
import com.acme.accounting.v1.ReconciliationApprovalServiceGrpc;
import com.acme.audit.v1.PushRetentionPolicyRequest;
import com.acme.audit.v1.RetentionPolicySyncServiceGrpc;
import com.acme.budgeting.v1.Budget;
import com.acme.budgeting.v1.BudgetCalculationServiceGrpc;
import com.acme.budgeting.v1.EstimateBudgetRequest;
import com.acme.expenses.v1.ExpensePolicyApprovalServiceGrpc;
import com.acme.expenses.v1.RecallExpensePolicyRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.fulfillment.v1.FulfillmentServiceGrpc;
import com.acme.fulfillment.v1.SearchFulfillmentsRequest;

/** Reads acme.expenses.v1.ExpensePolicyApprovalService/RecallExpensePolicy and hands what it keeps to the handoff of its kind. */
final class SyncExpensePolicyStatus {
    private SyncExpensePolicyStatus() {}

    /** What the job keeps of each RecallExpensePolicy response. */
    record Snapshot(String status, String message) {}

    /** Where the job hands each row. */
    interface Handoff {
        void send(Snapshot row);
    }

    /** Sends rows to acme.fulfillment.v1.FulfillmentService. */
    static final class FulfillmentHandoff implements Handoff {
        private final FulfillmentServiceGrpc.FulfillmentServiceBlockingStub stub;

        FulfillmentHandoff(ChannelRegistry channels) {
            this.stub = FulfillmentServiceGrpc.newBlockingStub(channels.lookup("acme.fulfillment.v1.FulfillmentService"));
        }

        @Override
        public void send(Snapshot row) {
            stub.searchFulfillments(SearchFulfillmentsRequest.newBuilder()
                    .setFilter(SearchFulfillmentsRequest.Filter.newBuilder().setQuery(row.message()))
                    .build());
        }
    }

    /** Passes rows to acme.accounting.v1.ReconciliationApprovalService. */
    static final class ReconciliationApprovalHandoff implements Handoff {
        private final ReconciliationApprovalServiceGrpc.ReconciliationApprovalServiceBlockingStub stub;

        ReconciliationApprovalHandoff(ChannelRegistry channels) {
            this.stub = ReconciliationApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.accounting.v1.ReconciliationApprovalService"));
        }

        @Override
        public void send(Snapshot row) {
            stub.delegateReconciliationApproval(DelegateReconciliationApprovalRequest.newBuilder()
                    .setReconciliation(Reconciliation.newBuilder().setSubject(row.status()))
                    .build());
        }
    }

    /** Hands rows to acme.budgeting.v1.BudgetCalculationService. */
    static final class BudgetCalculationHandoff implements Handoff {
        private final BudgetCalculationServiceGrpc.BudgetCalculationServiceBlockingStub stub;

        BudgetCalculationHandoff(ChannelRegistry channels) {
            this.stub = BudgetCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.BudgetCalculationService"));
        }

        @Override
        public void send(Snapshot row) {
            stub.estimateBudget(EstimateBudgetRequest.newBuilder()
                    .setBudget(Budget.newBuilder().setBudgetId(row.message()))
                    .build());
        }
    }

    /** Sends rows to acme.audit.v1.RetentionPolicySyncService. */
    static final class RetentionPolicySyncHandoff implements Handoff {
        private final RetentionPolicySyncServiceGrpc.RetentionPolicySyncServiceBlockingStub stub;

        RetentionPolicySyncHandoff(ChannelRegistry channels) {
            this.stub = RetentionPolicySyncServiceGrpc.newBlockingStub(channels.lookup("acme.audit.v1.RetentionPolicySyncService"));
        }

        @Override
        public void send(Snapshot row) {
            stub.pushRetentionPolicy(PushRetentionPolicyRequest.newBuilder().setReason(row.status()).build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = ExpensePolicyApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.ExpensePolicyApprovalService"));
        var reply = reader.recallExpensePolicy(RecallExpensePolicyRequest.newBuilder().setReason("default-sync-expense-policy-status").build());
        Snapshot row = new Snapshot(Text.normalize(reply.getResult().getStatus()), reply.getOutcome().getMessage());
        deliverSyncExpensePolicyStatus("budget-calculation", row, channels);
    }

    /** Hands a row to the handoff of its kind. */
    static void deliverSyncExpensePolicyStatus(String kind, Snapshot row, ChannelRegistry channels) {
        Handoff handoff = null;
        switch (kind) {
            case "fulfillment" -> handoff = new FulfillmentHandoff(channels);
            case "reconciliation-approval" -> handoff = new ReconciliationApprovalHandoff(channels);
            case "budget-calculation" -> handoff = new BudgetCalculationHandoff(channels);
            case "retention-policy-sync" -> handoff = new RetentionPolicySyncHandoff(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        }
        handoff.send(row);
    }
}
