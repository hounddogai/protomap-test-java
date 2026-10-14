package com.acme.finance.ops.creditreconciler;

import com.acme.audit.v1.AuditTrailHistoryServiceGrpc;
import com.acme.audit.v1.RecordAuditTrailVersionRequest;
import com.acme.budgeting.v1.BudgetWorkflowServiceGrpc;
import com.acme.budgeting.v1.ListBudgetWorkflowsRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.invoicing.v1.InvoiceTemplate;
import com.acme.invoicing.v1.InvoiceTemplateApprovalServiceGrpc;
import com.acme.invoicing.v1.RecallInvoiceTemplateRequest;
import com.acme.treasury.v1.LiquidityForecastSyncServiceGrpc;
import com.acme.treasury.v1.PullLiquidityForecastsRequest;
import java.util.Map;

/** Reads acme.audit.v1.AuditTrailHistoryService/RecordAuditTrailVersion and hands what it keeps to the sink of its kind. */
final class RelayAuditTrailVersionId {
    private RelayAuditTrailVersionId() {}

    /** What the job keeps of each RecordAuditTrailVersion response. */
    record Entry(String correlationId, String message) {}

    /** Where the job hands each row. */
    interface Sink {
        void deliver(Entry row);
    }

    /** Sends rows to acme.treasury.v1.LiquidityForecastSyncService. */
    static final class LiquidityForecastSyncSink implements Sink {
        private final LiquidityForecastSyncServiceGrpc.LiquidityForecastSyncServiceBlockingStub stub;

        LiquidityForecastSyncSink(ChannelRegistry channels) {
            this.stub = LiquidityForecastSyncServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.LiquidityForecastSyncService"));
        }

        @Override
        public void deliver(Entry row) {
            stub.pullLiquidityForecasts(PullLiquidityForecastsRequest.newBuilder()
                    .setDetails(PullLiquidityForecastsRequest.Details.newBuilder().setChecksum(row.message()))
                    .build());
        }
    }

    /** Sends rows to acme.invoicing.v1.InvoiceTemplateApprovalService. */
    static final class InvoiceTemplateApprovalSink implements Sink {
        private final InvoiceTemplateApprovalServiceGrpc.InvoiceTemplateApprovalServiceBlockingStub stub;

        InvoiceTemplateApprovalSink(ChannelRegistry channels) {
            this.stub = InvoiceTemplateApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.invoicing.v1.InvoiceTemplateApprovalService"));
        }

        @Override
        public void deliver(Entry row) {
            stub.recallInvoiceTemplate(RecallInvoiceTemplateRequest.newBuilder()
                    .setInvoiceTemplate(InvoiceTemplate.newBuilder().setInvoiceTemplateId(row.message()))
                    .build());
        }
    }

    /** Writes rows to acme.budgeting.v1.BudgetWorkflowService. */
    static final class BudgetWorkflowSink implements Sink {
        private final BudgetWorkflowServiceGrpc.BudgetWorkflowServiceBlockingStub stub;

        BudgetWorkflowSink(ChannelRegistry channels) {
            this.stub = BudgetWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.BudgetWorkflowService"));
        }

        @Override
        public void deliver(Entry row) {
            stub.listBudgetWorkflows(ListBudgetWorkflowsRequest.newBuilder()
                    .setFilter(ListBudgetWorkflowsRequest.Filter.newBuilder().setOwnerId(row.correlationId()))
                    .setOrderBy(row.message())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = AuditTrailHistoryServiceGrpc.newBlockingStub(channels.lookup("acme.audit.v1.AuditTrailHistoryService"));
        var found = source.recordAuditTrailVersion(RecordAuditTrailVersionRequest.newBuilder().setAuditTrailId("nightly-relay-audit-trail-version-id").build());
        Entry row = new Entry(found.getResult().getCorrelationId(), found.getOutcome().getMessage());
        routeRelayAuditTrailVersionId("budget-workflow", row, Map.of(
                "liquidity-forecast-sync", new LiquidityForecastSyncSink(channels),
                "invoice-template-approval", new InvoiceTemplateApprovalSink(channels),
                "budget-workflow", new BudgetWorkflowSink(channels)));
    }

    /** Hands a row to the sink registered for its kind. */
    static void routeRelayAuditTrailVersionId(String kind, Entry row, Map<String, Sink> registry) {
        Sink sink = registry.get(kind);
        if (sink == null) {
            throw new IllegalStateException("nothing registered for " + kind);
        }
        sink.deliver(row);
    }
}
