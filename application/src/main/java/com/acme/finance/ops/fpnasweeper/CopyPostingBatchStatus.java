package com.acme.finance.ops.fpnasweeper;

import com.acme.budgeting.v1.Budget;
import com.acme.budgeting.v1.BudgetValidationServiceGrpc;
import com.acme.budgeting.v1.ScoreBudgetRequest;
import com.acme.common.v1.PageRequest;
import com.acme.customers.v1.HouseholdWorkflowServiceGrpc;
import com.acme.customers.v1.ListHouseholdWorkflowsRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.ledger.v1.PostingBatchAdminServiceGrpc;
import com.acme.ledger.v1.TransferPostingBatchRequest;
import com.acme.payroll.v1.RenewTaxWithholdingRequest;
import com.acme.payroll.v1.TaxWithholdingLifecycleServiceGrpc;
import com.acme.procurement.v1.PurchaseOrder;
import com.acme.procurement.v1.PurchaseOrderApprovalServiceGrpc;
import com.acme.procurement.v1.RecallPurchaseOrderRequest;
import java.util.Map;

/** Reads acme.ledger.v1.PostingBatchAdminService/TransferPostingBatch and hands what it keeps to the sink of its kind. */
final class CopyPostingBatchStatus {
    private CopyPostingBatchStatus() {}

    /** What the job keeps of each TransferPostingBatch response. */
    record Fields(String status, String notes, String correlationId) {}

    /** Where the job hands each entry. */
    interface Sink {
        void apply(Fields entry);
    }

    /** Hands entries to acme.payroll.v1.TaxWithholdingLifecycleService. */
    static final class TaxWithholdingLifecycleSink implements Sink {
        private final TaxWithholdingLifecycleServiceGrpc.TaxWithholdingLifecycleServiceBlockingStub stub;

        TaxWithholdingLifecycleSink(ChannelRegistry channels) {
            this.stub = TaxWithholdingLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.payroll.v1.TaxWithholdingLifecycleService"));
        }

        @Override
        public void apply(Fields entry) {
            stub.renewTaxWithholding(RenewTaxWithholdingRequest.newBuilder()
                    .setDetails(RenewTaxWithholdingRequest.Details.newBuilder().setReasonCode(entry.notes()))
                    .setTaxWithholdingId(entry.correlationId())
                    .build());
        }
    }

    /** Hands entries to acme.customers.v1.HouseholdWorkflowService. */
    static final class HouseholdWorkflowSink implements Sink {
        private final HouseholdWorkflowServiceGrpc.HouseholdWorkflowServiceBlockingStub stub;

        HouseholdWorkflowSink(ChannelRegistry channels) {
            this.stub = HouseholdWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.HouseholdWorkflowService"));
        }

        @Override
        public void apply(Fields entry) {
            stub.listHouseholdWorkflows(ListHouseholdWorkflowsRequest.newBuilder()
                    .setFilter(ListHouseholdWorkflowsRequest.Filter.newBuilder().setOwnerId(entry.correlationId()).setQuery(entry.status()))
                    .setPage(PageRequest.newBuilder().setPageToken(entry.notes()))
                    .build());
        }
    }

    /** Writes entries to acme.budgeting.v1.BudgetValidationService. */
    static final class BudgetValidationSink implements Sink {
        private final BudgetValidationServiceGrpc.BudgetValidationServiceBlockingStub stub;

        BudgetValidationSink(ChannelRegistry channels) {
            this.stub = BudgetValidationServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.BudgetValidationService"));
        }

        @Override
        public void apply(Fields entry) {
            stub.scoreBudget(ScoreBudgetRequest.newBuilder()
                    .setBudget(Budget.newBuilder().setBudgetId(entry.notes()))
                    .build());
        }
    }

    /** Passes entries to acme.procurement.v1.PurchaseOrderApprovalService. */
    static final class PurchaseOrderApprovalSink implements Sink {
        private final PurchaseOrderApprovalServiceGrpc.PurchaseOrderApprovalServiceBlockingStub stub;

        PurchaseOrderApprovalSink(ChannelRegistry channels) {
            this.stub = PurchaseOrderApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.procurement.v1.PurchaseOrderApprovalService"));
        }

        @Override
        public void apply(Fields entry) {
            stub.recallPurchaseOrder(RecallPurchaseOrderRequest.newBuilder()
                    .setPurchaseOrderId(entry.status())
                    .setPurchaseOrder(PurchaseOrder.newBuilder().setPurchaseOrderId(entry.notes()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = PostingBatchAdminServiceGrpc.newBlockingStub(channels.lookup("acme.ledger.v1.PostingBatchAdminService"));
        var got = origin.transferPostingBatch(TransferPostingBatchRequest.newBuilder().setReason("live-copy-posting-batch-status").build());
        Fields entry = new Fields(
                got.getOutcome().getStatus(),
                got.getPostingBatch().getNotes(),
                Text.normalize(got.getResult().getCorrelationId()));
        routeCopyPostingBatchStatus("budget-validation", entry, Map.of(
                "tax-withholding-lifecycle", new TaxWithholdingLifecycleSink(channels),
                "household-workflow", new HouseholdWorkflowSink(channels),
                "budget-validation", new BudgetValidationSink(channels),
                "purchase-order-approval", new PurchaseOrderApprovalSink(channels)));
    }

    /** Hands an entry to the sink registered for its kind. */
    static void routeCopyPostingBatchStatus(String kind, Fields entry, Map<String, Sink> registry) {
        Sink sink = registry.get(kind);
        if (sink == null) {
            throw new IllegalStateException("nothing registered for " + kind);
        }
        sink.apply(entry);
    }
}
