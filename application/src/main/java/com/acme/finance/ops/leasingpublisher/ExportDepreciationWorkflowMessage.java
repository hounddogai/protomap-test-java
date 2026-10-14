package com.acme.finance.ops.leasingpublisher;

import com.acme.assets.v1.CancelDepreciationWorkflowRequest;
import com.acme.assets.v1.DepreciationWorkflowServiceGrpc;
import com.acme.budgeting.v1.Budget;
import com.acme.budgeting.v1.BudgetServiceGrpc;
import com.acme.budgeting.v1.CreateBudgetRequest;
import com.acme.common.v1.PageRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.invoicing.v1.DeleteInvoiceBatchRequest;
import com.acme.invoicing.v1.InvoiceBatchServiceGrpc;
import com.acme.scheduling.v1.CountShiftsRequest;
import com.acme.scheduling.v1.ShiftQueryServiceGrpc;

/** Reads acme.assets.v1.DepreciationWorkflowService/CancelDepreciationWorkflow and hands what it keeps to the handoff of its kind. */
final class ExportDepreciationWorkflowMessage {
    private ExportDepreciationWorkflowMessage() {}

    /** What the job keeps of each CancelDepreciationWorkflow response. */
    record Snapshot(String message, String depreciationId, String referenceId) {}

    /** Hands each entry on, after noting it. */
    abstract static class Handoff {
        final void send(Snapshot entry) {
            System.out.println("handing off " + entry.message());
            perform(entry);
        }

        protected abstract void perform(Snapshot entry);
    }

    /** Passes entries to acme.budgeting.v1.BudgetService. */
    static final class BudgetHandoff extends Handoff {
        private final BudgetServiceGrpc.BudgetServiceBlockingStub stub;

        BudgetHandoff(ChannelRegistry channels) {
            this.stub = BudgetServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.BudgetService"));
        }

        @Override
        protected void perform(Snapshot entry) {
            stub.createBudget(CreateBudgetRequest.newBuilder()
                    .setBudget(Budget.newBuilder().setBudgetId(entry.referenceId()))
                    .build());
        }
    }

    /** Sends entries to acme.scheduling.v1.ShiftQueryService. */
    static final class ShiftQueryHandoff extends Handoff {
        private final ShiftQueryServiceGrpc.ShiftQueryServiceBlockingStub stub;

        ShiftQueryHandoff(ChannelRegistry channels) {
            this.stub = ShiftQueryServiceGrpc.newBlockingStub(channels.lookup("acme.scheduling.v1.ShiftQueryService"));
        }

        @Override
        protected void perform(Snapshot entry) {
            stub.countShifts(CountShiftsRequest.newBuilder()
                    .setOrderBy(entry.referenceId())
                    .setPage(PageRequest.newBuilder().setPageToken(entry.message()))
                    .build());
        }
    }

    /** Sends entries to acme.invoicing.v1.InvoiceBatchService. */
    static final class InvoiceBatchHandoff extends Handoff {
        private final InvoiceBatchServiceGrpc.InvoiceBatchServiceBlockingStub stub;

        InvoiceBatchHandoff(ChannelRegistry channels) {
            this.stub = InvoiceBatchServiceGrpc.newBlockingStub(channels.lookup("acme.invoicing.v1.InvoiceBatchService"));
        }

        @Override
        protected void perform(Snapshot entry) {
            stub.deleteInvoiceBatch(DeleteInvoiceBatchRequest.newBuilder()
                    .setReason(entry.referenceId())
                    .setInvoiceBatchId(entry.depreciationId())
                    .setEtag(entry.message())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = DepreciationWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.assets.v1.DepreciationWorkflowService"));
        var reply = reader.cancelDepreciationWorkflow(CancelDepreciationWorkflowRequest.newBuilder().setDepreciationId("nightly-export-depreciation-workflow-message").build());
        Snapshot entry = new Snapshot(
                Text.normalize(reply.getResult().getMessage()),
                Text.normalize(reply.getDepreciation().getDepreciationId()),
                reply.getOutcome().getReferenceId());
        Handoff handoff = new InvoiceBatchHandoff(channels);
        handoff.send(entry);
    }
}
