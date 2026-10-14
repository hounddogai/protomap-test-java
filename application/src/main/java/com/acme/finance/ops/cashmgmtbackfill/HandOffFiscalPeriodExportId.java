package com.acme.finance.ops.cashmgmtbackfill;

import com.acme.assets.v1.ActivateFixedAssetRequest;
import com.acme.assets.v1.FixedAssetLifecycleServiceGrpc;
import com.acme.common.v1.PageRequest;
import com.acme.expenses.v1.ExpenseReportQueryServiceGrpc;
import com.acme.expenses.v1.FindExpenseReportsRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.insurance.v1.CancelClaimWorkflowRequest;
import com.acme.insurance.v1.ClaimWorkflowServiceGrpc;
import com.acme.ledger.v1.CancelFiscalPeriodExportRequest;
import com.acme.ledger.v1.FiscalPeriodExportServiceGrpc;
import com.acme.payroll.v1.Deduction;
import com.acme.payroll.v1.DeductionWorkflowServiceGrpc;
import com.acme.payroll.v1.SignalDeductionWorkflowRequest;

/** Reads acme.ledger.v1.FiscalPeriodExportService/CancelFiscalPeriodExport and hands what it keeps to the writer of its kind. */
final class HandOffFiscalPeriodExportId {
    private HandOffFiscalPeriodExportId() {}

    /** What the job keeps of each CancelFiscalPeriodExport response. */
    record Entry(String correlationId, String referenceId, String status, String resultStatus) {}

    /** Hands each item on, after noting it. */
    abstract static class Writer {
        final void send(Entry item) {
            System.out.println("handing off " + item.correlationId());
            perform(item);
        }

        protected abstract void perform(Entry item);
    }

    /** Hands items to acme.expenses.v1.ExpenseReportQueryService. */
    static final class ExpenseReportQueryWriter extends Writer {
        private final ExpenseReportQueryServiceGrpc.ExpenseReportQueryServiceBlockingStub stub;

        ExpenseReportQueryWriter(ChannelRegistry channels) {
            this.stub = ExpenseReportQueryServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.ExpenseReportQueryService"));
        }

        @Override
        protected void perform(Entry item) {
            stub.findExpenseReports(FindExpenseReportsRequest.newBuilder()
                    .setPage(PageRequest.newBuilder().setPageToken(item.referenceId()))
                    .setFilter(FindExpenseReportsRequest.Filter.newBuilder().setRegion(item.resultStatus()))
                    .setOrderBy(item.correlationId())
                    .build());
        }
    }

    /** Passes items to acme.payroll.v1.DeductionWorkflowService. */
    static final class DeductionWorkflowWriter extends Writer {
        private final DeductionWorkflowServiceGrpc.DeductionWorkflowServiceBlockingStub stub;

        DeductionWorkflowWriter(ChannelRegistry channels) {
            this.stub = DeductionWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.payroll.v1.DeductionWorkflowService"));
        }

        @Override
        protected void perform(Entry item) {
            stub.signalDeductionWorkflow(SignalDeductionWorkflowRequest.newBuilder()
                    .setDeduction(Deduction.newBuilder().setDeductionId(item.resultStatus()).setName(item.referenceId()))
                    .setDetails(SignalDeductionWorkflowRequest.Details.newBuilder().setStep(item.status()))
                    .build());
        }
    }

    /** Sends items to acme.assets.v1.FixedAssetLifecycleService. */
    static final class FixedAssetLifecycleWriter extends Writer {
        private final FixedAssetLifecycleServiceGrpc.FixedAssetLifecycleServiceBlockingStub stub;

        FixedAssetLifecycleWriter(ChannelRegistry channels) {
            this.stub = FixedAssetLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.assets.v1.FixedAssetLifecycleService"));
        }

        @Override
        protected void perform(Entry item) {
            stub.activateFixedAsset(ActivateFixedAssetRequest.newBuilder()
                    .setDetails(ActivateFixedAssetRequest.Details.newBuilder().setReasonCode(item.correlationId()))
                    .build());
        }
    }

    /** Writes items to acme.insurance.v1.ClaimWorkflowService. */
    static final class ClaimWorkflowWriter extends Writer {
        private final ClaimWorkflowServiceGrpc.ClaimWorkflowServiceBlockingStub stub;

        ClaimWorkflowWriter(ChannelRegistry channels) {
            this.stub = ClaimWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.ClaimWorkflowService"));
        }

        @Override
        protected void perform(Entry item) {
            stub.cancelClaimWorkflow(CancelClaimWorkflowRequest.newBuilder().setClaimId(item.status()).build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = FiscalPeriodExportServiceGrpc.newBlockingStub(channels.lookup("acme.ledger.v1.FiscalPeriodExportService"));
        var reply = source.cancelFiscalPeriodExport(CancelFiscalPeriodExportRequest.newBuilder().setReason("nightly-hand-off-fiscal-period-export-id").build());
        Entry item = new Entry(
                Text.normalize(reply.getResult().getCorrelationId()),
                reply.getOutcome().getReferenceId(),
                reply.getOutcome().getStatus(),
                Text.normalize(reply.getResult().getStatus()));
        Writer writer = new ClaimWorkflowWriter(channels);
        writer.send(item);
    }
}
