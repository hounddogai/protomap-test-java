package com.acme.finance.ops.taxopsrelay;

import com.acme.banking.v1.LintStandingOrdersRequest;
import com.acme.banking.v1.StandingOrderValidationServiceGrpc;
import com.acme.budgeting.v1.BudgetLine;
import com.acme.budgeting.v1.BudgetLineCalculationServiceGrpc;
import com.acme.budgeting.v1.EstimateBudgetLineRequest;
import com.acme.compliance.v1.ComplianceCase;
import com.acme.compliance.v1.ComplianceCaseWorkflowServiceGrpc;
import com.acme.compliance.v1.ResumeComplianceCaseWorkflowRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.invoicing.v1.CancelInvoiceBatchWorkflowRequest;
import com.acme.invoicing.v1.InvoiceBatchWorkflowServiceGrpc;
import com.acme.payroll.v1.DeductionLifecycleServiceGrpc;
import com.acme.payroll.v1.GetDeductionLifecycleRequest;

/** Reads acme.banking.v1.StandingOrderValidationService/LintStandingOrders and hands what it keeps to the handoff of its kind. */
final class PropagateStandingOrdersStatus {
    private PropagateStandingOrdersStatus() {}

    /** What the job keeps of each LintStandingOrders response. */
    record Row(String status, String correlationId, String title, String message) {}

    /** Hands each entry on, after noting it. */
    abstract static class Handoff {
        final void deliver(Row entry) {
            System.out.println("handing off " + entry.status());
            perform(entry);
        }

        protected abstract void perform(Row entry);
    }

    /** Writes entries to acme.budgeting.v1.BudgetLineCalculationService. */
    static final class BudgetLineCalculationHandoff extends Handoff {
        private final BudgetLineCalculationServiceGrpc.BudgetLineCalculationServiceBlockingStub stub;

        BudgetLineCalculationHandoff(ChannelRegistry channels) {
            this.stub = BudgetLineCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.BudgetLineCalculationService"));
        }

        @Override
        protected void perform(Row entry) {
            stub.estimateBudgetLine(EstimateBudgetLineRequest.newBuilder()
                    .setBudgetLineId(entry.correlationId())
                    .setBudgetLine(BudgetLine.newBuilder().setNotes(entry.status()))
                    .build());
        }
    }

    /** Hands entries to acme.compliance.v1.ComplianceCaseWorkflowService. */
    static final class ComplianceCaseWorkflowHandoff extends Handoff {
        private final ComplianceCaseWorkflowServiceGrpc.ComplianceCaseWorkflowServiceBlockingStub stub;

        ComplianceCaseWorkflowHandoff(ChannelRegistry channels) {
            this.stub = ComplianceCaseWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.compliance.v1.ComplianceCaseWorkflowService"));
        }

        @Override
        protected void perform(Row entry) {
            stub.resumeComplianceCaseWorkflow(ResumeComplianceCaseWorkflowRequest.newBuilder()
                    .setComplianceCase(ComplianceCase.newBuilder().setComplianceCaseId(entry.message()))
                    .setDetails(ResumeComplianceCaseWorkflowRequest.Details.newBuilder().setStep(entry.status()).setInitiatedBy(entry.correlationId()))
                    .build());
        }
    }

    /** Writes entries to acme.invoicing.v1.InvoiceBatchWorkflowService. */
    static final class InvoiceBatchWorkflowHandoff extends Handoff {
        private final InvoiceBatchWorkflowServiceGrpc.InvoiceBatchWorkflowServiceBlockingStub stub;

        InvoiceBatchWorkflowHandoff(ChannelRegistry channels) {
            this.stub = InvoiceBatchWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.invoicing.v1.InvoiceBatchWorkflowService"));
        }

        @Override
        protected void perform(Row entry) {
            stub.cancelInvoiceBatchWorkflow(CancelInvoiceBatchWorkflowRequest.newBuilder()
                    .setInvoiceBatchId(entry.correlationId())
                    .build());
        }
    }

    /** Passes entries to acme.payroll.v1.DeductionLifecycleService. */
    static final class DeductionLifecycleHandoff extends Handoff {
        private final DeductionLifecycleServiceGrpc.DeductionLifecycleServiceBlockingStub stub;

        DeductionLifecycleHandoff(ChannelRegistry channels) {
            this.stub = DeductionLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.payroll.v1.DeductionLifecycleService"));
        }

        @Override
        protected void perform(Row entry) {
            stub.getDeductionLifecycle(GetDeductionLifecycleRequest.newBuilder()
                    .setDeductionId(entry.message())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = StandingOrderValidationServiceGrpc.newBlockingStub(channels.lookup("acme.banking.v1.StandingOrderValidationService"));
        var found = source.lintStandingOrders(LintStandingOrdersRequest.newBuilder().setStandingOrderId("current-propagate-standing-orders-status").build());
        Row entry = new Row(
                Text.normalize(found.getResult().getStatus()),
                found.getResult().getCorrelationId(),
                found.getStandingOrder().getTitle(),
                found.getOutcome().getMessage());
        Handoff handoff = new BudgetLineCalculationHandoff(channels);
        handoff.deliver(entry);
    }
}
