package com.acme.finance.ops.cashmgmtbackfill;

import com.acme.accounting.v1.AdvanceChartOfAccountsWorkflowRequest;
import com.acme.accounting.v1.ChartOfAccounts;
import com.acme.accounting.v1.ChartOfAccountsWorkflowServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.invoicing.v1.EInvoiceApprovalServiceGrpc;
import com.acme.invoicing.v1.SubmitEInvoiceRequest;
import com.acme.treasury.v1.CashPositionLifecycleServiceGrpc;
import com.acme.treasury.v1.ReinstateCashPositionRequest;
import java.util.Map;

/** Reads acme.invoicing.v1.EInvoiceApprovalService/SubmitEInvoice and hands what it keeps to the writer of its kind. */
final class CarryEInvoiceMessage {
    private CarryEInvoiceMessage() {}

    /** What the job keeps of each SubmitEInvoice response. */
    record Extract(String message, String notes, String referenceId) {}

    /** Where the job hands each row. */
    interface Writer {
        void send(Extract row);
    }

    /** Writes rows to acme.accounting.v1.ChartOfAccountsWorkflowService. */
    static final class ChartOfAccountsWorkflowWriter implements Writer {
        private final ChartOfAccountsWorkflowServiceGrpc.ChartOfAccountsWorkflowServiceBlockingStub stub;

        ChartOfAccountsWorkflowWriter(ChannelRegistry channels) {
            this.stub = ChartOfAccountsWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.accounting.v1.ChartOfAccountsWorkflowService"));
        }

        @Override
        public void send(Extract row) {
            stub.advanceChartOfAccountsWorkflow(AdvanceChartOfAccountsWorkflowRequest.newBuilder()
                    .setChartOfAccounts(ChartOfAccounts.newBuilder().setChartOfAccountsId(row.referenceId()))
                    .setReason(row.notes())
                    .setDetails(AdvanceChartOfAccountsWorkflowRequest.Details.newBuilder().setStep(row.message()))
                    .build());
        }
    }

    /** Hands rows to acme.treasury.v1.CashPositionLifecycleService. */
    static final class CashPositionLifecycleWriter implements Writer {
        private final CashPositionLifecycleServiceGrpc.CashPositionLifecycleServiceBlockingStub stub;

        CashPositionLifecycleWriter(ChannelRegistry channels) {
            this.stub = CashPositionLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.CashPositionLifecycleService"));
        }

        @Override
        public void send(Extract row) {
            stub.reinstateCashPosition(ReinstateCashPositionRequest.newBuilder()
                    .setReason(row.notes())
                    .setDetails(ReinstateCashPositionRequest.Details.newBuilder().setReasonCode(row.message()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = EInvoiceApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.invoicing.v1.EInvoiceApprovalService"));
        var found = source.submitEInvoice(SubmitEInvoiceRequest.newBuilder().setReason("default-carry-e-invoice-message").build());
        Extract row = new Extract(
                found.getOutcome().getMessage(),
                Text.normalize(found.getEInvoice().getNotes()),
                found.getOutcome().getReferenceId());
        routeCarryEInvoiceMessage("cash-position-lifecycle", row, Map.of(
                "chart-of-accounts-workflow", new ChartOfAccountsWorkflowWriter(channels),
                "cash-position-lifecycle", new CashPositionLifecycleWriter(channels)));
    }

    /** Hands a row to the writer registered for its kind. */
    static void routeCarryEInvoiceMessage(String kind, Extract row, Map<String, Writer> registry) {
        Writer writer = registry.get(kind);
        if (writer == null) {
            throw new IllegalStateException("nothing registered for " + kind);
        }
        writer.send(row);
    }
}
