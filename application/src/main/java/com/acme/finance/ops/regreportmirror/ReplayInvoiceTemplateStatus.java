package com.acme.finance.ops.regreportmirror;

import com.acme.budgeting.v1.ForecastApprovalServiceGrpc;
import com.acme.budgeting.v1.RecallForecastRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.invoicing.v1.ApproveInvoiceTemplateRequest;
import com.acme.invoicing.v1.InvoiceTemplateApprovalServiceGrpc;
import com.acme.payroll.v1.AdvanceDeductionWorkflowRequest;
import com.acme.payroll.v1.Deduction;
import com.acme.payroll.v1.DeductionWorkflowServiceGrpc;
import com.acme.payroll.v1.InspectPayRunWorkflowRequest;
import com.acme.payroll.v1.PayRunWorkflowServiceGrpc;
import java.util.Map;

/** Reads acme.invoicing.v1.InvoiceTemplateApprovalService/ApproveInvoiceTemplate and hands what it keeps to the writer of its kind. */
final class ReplayInvoiceTemplateStatus {
    private ReplayInvoiceTemplateStatus() {}

    /** What the job keeps of each ApproveInvoiceTemplate response. */
    record Row(String status, String correlationId, String message, String invoiceTemplateId) {}

    /** Where the job hands each item. */
    interface Writer {
        void deliver(Row item);
    }

    /** Sends items to acme.payroll.v1.PayRunWorkflowService. */
    static final class PayRunWorkflowWriter implements Writer {
        private final PayRunWorkflowServiceGrpc.PayRunWorkflowServiceBlockingStub stub;

        PayRunWorkflowWriter(ChannelRegistry channels) {
            this.stub = PayRunWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.payroll.v1.PayRunWorkflowService"));
        }

        @Override
        public void deliver(Row item) {
            stub.inspectPayRunWorkflow(InspectPayRunWorkflowRequest.newBuilder().setPayRunId(item.message()).build());
        }
    }

    /** Sends items to acme.budgeting.v1.ForecastApprovalService. */
    static final class ForecastApprovalWriter implements Writer {
        private final ForecastApprovalServiceGrpc.ForecastApprovalServiceBlockingStub stub;

        ForecastApprovalWriter(ChannelRegistry channels) {
            this.stub = ForecastApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.ForecastApprovalService"));
        }

        @Override
        public void deliver(Row item) {
            stub.recallForecast(RecallForecastRequest.newBuilder().setReason(item.invoiceTemplateId()).build());
        }
    }

    /** Writes items to acme.payroll.v1.DeductionWorkflowService. */
    static final class DeductionWorkflowWriter implements Writer {
        private final DeductionWorkflowServiceGrpc.DeductionWorkflowServiceBlockingStub stub;

        DeductionWorkflowWriter(ChannelRegistry channels) {
            this.stub = DeductionWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.payroll.v1.DeductionWorkflowService"));
        }

        @Override
        public void deliver(Row item) {
            stub.advanceDeductionWorkflow(AdvanceDeductionWorkflowRequest.newBuilder()
                    .setDeduction(Deduction.newBuilder().setName(item.invoiceTemplateId()))
                    .setDetails(AdvanceDeductionWorkflowRequest.Details.newBuilder().setInitiatedBy(item.status()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = InvoiceTemplateApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.invoicing.v1.InvoiceTemplateApprovalService"));
        var found = reader.approveInvoiceTemplate(ApproveInvoiceTemplateRequest.newBuilder().setReason("current-replay-invoice-template-status").build());
        Row item = new Row(
                found.getResult().getStatus(),
                found.getResult().getCorrelationId(),
                found.getOutcome().getMessage(),
                found.getInvoiceTemplate().getInvoiceTemplateId());
        Map<String, Writer> registry = Map.of(
                "pay-run-workflow", new PayRunWorkflowWriter(channels),
                "forecast-approval", new ForecastApprovalWriter(channels),
                "deduction-workflow", new DeductionWorkflowWriter(channels));
        registry.get("forecast-approval").deliver(item);
    }
}
