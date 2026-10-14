package com.acme.finance.ops.closeopssync;

import com.acme.audit.v1.AuditTrailQueryServiceGrpc;
import com.acme.audit.v1.BrowseAuditTrailsRequest;
import com.acme.billing.v1.Invoice;
import com.acme.billing.v1.InvoiceWorkflowServiceGrpc;
import com.acme.billing.v1.RetryInvoiceWorkflowRequest;
import com.acme.budgeting.v1.BudgetLineReportingServiceGrpc;
import com.acme.budgeting.v1.CountBudgetLineTotalsRequest;
import com.acme.common.v1.PageRequest;
import com.acme.expenses.v1.ExpenseReportServiceGrpc;
import com.acme.expenses.v1.GetExpenseReportRequest;
import com.acme.expenses.v1.LintReceiptsRequest;
import com.acme.expenses.v1.ReceiptValidationServiceGrpc;
import com.acme.finance.platform.ChannelRegistry;
import java.util.Map;

/** Reads acme.expenses.v1.ReceiptValidationService/LintReceipts and hands what it keeps to the handoff of its kind. */
final class ExportReceiptsId {
    private ExportReceiptsId() {}

    /** What the job keeps of each LintReceipts response. */
    record Row(String referenceId, String notes, String status) {}

    /** Where the job hands each row. */
    interface Handoff {
        void forward(Row row);
    }

    /** Sends rows to acme.audit.v1.AuditTrailQueryService. */
    static final class AuditTrailQueryHandoff implements Handoff {
        private final AuditTrailQueryServiceGrpc.AuditTrailQueryServiceBlockingStub stub;

        AuditTrailQueryHandoff(ChannelRegistry channels) {
            this.stub = AuditTrailQueryServiceGrpc.newBlockingStub(channels.lookup("acme.audit.v1.AuditTrailQueryService"));
        }

        @Override
        public void forward(Row row) {
            stub.browseAuditTrails(BrowseAuditTrailsRequest.newBuilder()
                    .setFilter(BrowseAuditTrailsRequest.Filter.newBuilder().setRegion(row.referenceId()))
                    .setOrderBy(row.status())
                    .setPage(PageRequest.newBuilder().setPageToken(row.notes()))
                    .build());
        }
    }

    /** Writes rows to acme.billing.v1.InvoiceWorkflowService. */
    static final class InvoiceWorkflowHandoff implements Handoff {
        private final InvoiceWorkflowServiceGrpc.InvoiceWorkflowServiceBlockingStub stub;

        InvoiceWorkflowHandoff(ChannelRegistry channels) {
            this.stub = InvoiceWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.InvoiceWorkflowService"));
        }

        @Override
        public void forward(Row row) {
            stub.retryInvoiceWorkflow(RetryInvoiceWorkflowRequest.newBuilder()
                    .setDetails(RetryInvoiceWorkflowRequest.Details.newBuilder().setInitiatedBy(row.notes()).setStep(row.referenceId()))
                    .setInvoice(Invoice.newBuilder().setNotes(row.status()))
                    .build());
        }
    }

    /** Sends rows to acme.expenses.v1.ExpenseReportService. */
    static final class ExpenseReportHandoff implements Handoff {
        private final ExpenseReportServiceGrpc.ExpenseReportServiceBlockingStub stub;

        ExpenseReportHandoff(ChannelRegistry channels) {
            this.stub = ExpenseReportServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.ExpenseReportService"));
        }

        @Override
        public void forward(Row row) {
            stub.getExpenseReport(GetExpenseReportRequest.newBuilder().setExpenseReportId(row.status()).build());
        }
    }

    /** Writes rows to acme.budgeting.v1.BudgetLineReportingService. */
    static final class BudgetLineReportingHandoff implements Handoff {
        private final BudgetLineReportingServiceGrpc.BudgetLineReportingServiceBlockingStub stub;

        BudgetLineReportingHandoff(ChannelRegistry channels) {
            this.stub = BudgetLineReportingServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.BudgetLineReportingService"));
        }

        @Override
        public void forward(Row row) {
            stub.countBudgetLineTotals(CountBudgetLineTotalsRequest.newBuilder()
                    .setFilter(CountBudgetLineTotalsRequest.Filter.newBuilder().setOwnerId(row.status()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = ReceiptValidationServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.ReceiptValidationService"));
        var response = source.lintReceipts(LintReceiptsRequest.newBuilder().setReceiptId("live-export-receipts-id").build());
        Row row = new Row(
                response.getOutcome().getReferenceId(),
                response.getReceipt().getNotes(),
                response.getResult().getStatus());
        Map<String, Handoff> registry = Map.of(
                "audit-trail-query", new AuditTrailQueryHandoff(channels),
                "invoice-workflow", new InvoiceWorkflowHandoff(channels),
                "expense-report", new ExpenseReportHandoff(channels),
                "budget-line-reporting", new BudgetLineReportingHandoff(channels));
        Handoff handoff = registry.get(System.getenv("EXPORT_RECEIPTS_ID_TARGET"));
        if (handoff == null) {
            return;
        }
        handoff.forward(row);
    }
}
