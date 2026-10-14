package com.acme.finance.ops.creditrelay;

import com.acme.budgeting.v1.AdvanceBudgetLineWorkflowRequest;
import com.acme.budgeting.v1.BudgetLine;
import com.acme.budgeting.v1.BudgetLineWorkflowServiceGrpc;
import com.acme.compliance.v1.ControlCalculationServiceGrpc;
import com.acme.compliance.v1.QuoteControlRequest;
import com.acme.driverapp.v1.DriverHomeQueryServiceGrpc;
import com.acme.driverapp.v1.SummarizeDriverHomesRequest;
import com.acme.expenses.v1.ExpenseReportQueryServiceGrpc;
import com.acme.expenses.v1.FindExpenseReportsRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.invoicing.v1.InvoiceBatch;
import com.acme.invoicing.v1.InvoiceBatchWorkflowServiceGrpc;
import com.acme.invoicing.v1.PauseInvoiceBatchWorkflowRequest;
import java.util.Map;

/** Reads acme.compliance.v1.ControlCalculationService/QuoteControl and hands what it keeps to the target of its kind. */
final class SyncControlDescription {
    private SyncControlDescription() {}

    /** What the job keeps of each QuoteControl response. */
    record Entry(String description, String currencyCode) {}

    /** Where the job hands each row. */
    interface Target {
        void forward(Entry row);
    }

    /** Sends rows to acme.budgeting.v1.BudgetLineWorkflowService. */
    static final class BudgetLineWorkflowTarget implements Target {
        private final BudgetLineWorkflowServiceGrpc.BudgetLineWorkflowServiceBlockingStub stub;

        BudgetLineWorkflowTarget(ChannelRegistry channels) {
            this.stub = BudgetLineWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.BudgetLineWorkflowService"));
        }

        @Override
        public void forward(Entry row) {
            stub.advanceBudgetLineWorkflow(AdvanceBudgetLineWorkflowRequest.newBuilder()
                    .setBudgetLine(BudgetLine.newBuilder().setBudgetLineId(row.currencyCode()))
                    .build());
        }
    }

    /** Passes rows to acme.expenses.v1.ExpenseReportQueryService. */
    static final class ExpenseReportQueryTarget implements Target {
        private final ExpenseReportQueryServiceGrpc.ExpenseReportQueryServiceBlockingStub stub;

        ExpenseReportQueryTarget(ChannelRegistry channels) {
            this.stub = ExpenseReportQueryServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.ExpenseReportQueryService"));
        }

        @Override
        public void forward(Entry row) {
            stub.findExpenseReports(FindExpenseReportsRequest.newBuilder()
                    .setFilter(FindExpenseReportsRequest.Filter.newBuilder().setQuery(row.currencyCode()))
                    .build());
        }
    }

    /** Writes rows to acme.invoicing.v1.InvoiceBatchWorkflowService. */
    static final class InvoiceBatchWorkflowTarget implements Target {
        private final InvoiceBatchWorkflowServiceGrpc.InvoiceBatchWorkflowServiceBlockingStub stub;

        InvoiceBatchWorkflowTarget(ChannelRegistry channels) {
            this.stub = InvoiceBatchWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.invoicing.v1.InvoiceBatchWorkflowService"));
        }

        @Override
        public void forward(Entry row) {
            stub.pauseInvoiceBatchWorkflow(PauseInvoiceBatchWorkflowRequest.newBuilder()
                    .setInvoiceBatch(InvoiceBatch.newBuilder().setInvoiceBatchId(row.description()))
                    .setDetails(PauseInvoiceBatchWorkflowRequest.Details.newBuilder().setStep(row.currencyCode()))
                    .build());
        }
    }

    /** Hands rows to acme.driverapp.v1.DriverHomeQueryService. */
    static final class DriverHomeQueryTarget implements Target {
        private final DriverHomeQueryServiceGrpc.DriverHomeQueryServiceBlockingStub stub;

        DriverHomeQueryTarget(ChannelRegistry channels) {
            this.stub = DriverHomeQueryServiceGrpc.newBlockingStub(channels.lookup("acme.driverapp.v1.DriverHomeQueryService"));
        }

        @Override
        public void forward(Entry row) {
            stub.summarizeDriverHomes(SummarizeDriverHomesRequest.newBuilder().setReason(row.description()).build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = ControlCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.compliance.v1.ControlCalculationService"));
        var reply = origin.quoteControl(QuoteControlRequest.newBuilder().setReason("default-sync-control-description").build());
        Entry row = new Entry(
                Text.normalize(reply.getControl().getDescription()),
                reply.getBreakdown().getCurrencyCode());
        Map<String, Target> registry = Map.of(
                "budget-line-workflow", new BudgetLineWorkflowTarget(channels),
                "expense-report-query", new ExpenseReportQueryTarget(channels),
                "invoice-batch-workflow", new InvoiceBatchWorkflowTarget(channels),
                "driver-home-query", new DriverHomeQueryTarget(channels));
        for (String kind : registry.keySet()) {
            if (!kind.equals("budget-line-workflow")) {
                continue;
            }
            registry.get(kind).forward(row);
        }
    }
}
