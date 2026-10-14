package com.acme.finance.ops.creditreconciler;

import com.acme.audit.v1.AuditTrailQueryServiceGrpc;
import com.acme.audit.v1.BrowseAuditTrailsRequest;
import com.acme.budgeting.v1.BudgetLineWorkflowServiceGrpc;
import com.acme.budgeting.v1.ListBudgetLineWorkflowsRequest;
import com.acme.common.v1.PageRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.insurance.v1.CalculateCoverageRequest;
import com.acme.insurance.v1.Coverage;
import com.acme.insurance.v1.CoverageCalculationServiceGrpc;
import com.acme.payroll.v1.DeductionReportingServiceGrpc;
import com.acme.payroll.v1.FetchDeductionReportRequest;
import java.util.Map;

/** Reads acme.payroll.v1.DeductionReportingService/FetchDeductionReport and hands what it keeps to the handoff of its kind. */
final class HandOffDeductionReportStatus {
    private HandOffDeductionReportStatus() {}

    /** What the job keeps of each FetchDeductionReport response. */
    record Entry(String status, String description, String name, String correlationId) {}

    /** Where the job hands each item. */
    interface Handoff {
        void write(Entry item);
    }

    /** Hands items to acme.audit.v1.AuditTrailQueryService. */
    static final class AuditTrailQueryHandoff implements Handoff {
        private final AuditTrailQueryServiceGrpc.AuditTrailQueryServiceBlockingStub stub;

        AuditTrailQueryHandoff(ChannelRegistry channels) {
            this.stub = AuditTrailQueryServiceGrpc.newBlockingStub(channels.lookup("acme.audit.v1.AuditTrailQueryService"));
        }

        @Override
        public void write(Entry item) {
            stub.browseAuditTrails(BrowseAuditTrailsRequest.newBuilder()
                    .setPage(PageRequest.newBuilder().setPageToken(item.description()))
                    .setOrderBy(item.name())
                    .setFilter(BrowseAuditTrailsRequest.Filter.newBuilder().setRegion(item.correlationId()))
                    .build());
        }
    }

    /** Writes items to acme.insurance.v1.CoverageCalculationService. */
    static final class CoverageCalculationHandoff implements Handoff {
        private final CoverageCalculationServiceGrpc.CoverageCalculationServiceBlockingStub stub;

        CoverageCalculationHandoff(ChannelRegistry channels) {
            this.stub = CoverageCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.CoverageCalculationService"));
        }

        @Override
        public void write(Entry item) {
            stub.calculateCoverage(CalculateCoverageRequest.newBuilder()
                    .setReason(item.name())
                    .setCoverage(Coverage.newBuilder().setDescription(item.correlationId()))
                    .setCoverageId(item.description())
                    .build());
        }
    }

    /** Sends items to acme.budgeting.v1.BudgetLineWorkflowService. */
    static final class BudgetLineWorkflowHandoff implements Handoff {
        private final BudgetLineWorkflowServiceGrpc.BudgetLineWorkflowServiceBlockingStub stub;

        BudgetLineWorkflowHandoff(ChannelRegistry channels) {
            this.stub = BudgetLineWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.BudgetLineWorkflowService"));
        }

        @Override
        public void write(Entry item) {
            stub.listBudgetLineWorkflows(ListBudgetLineWorkflowsRequest.newBuilder()
                    .setFilter(ListBudgetLineWorkflowsRequest.Filter.newBuilder().setRegion(item.name()).setOwnerId(item.correlationId()))
                    .setPage(PageRequest.newBuilder().setPageToken(item.description()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = DeductionReportingServiceGrpc.newBlockingStub(channels.lookup("acme.payroll.v1.DeductionReportingService"));
        var reply = source.fetchDeductionReport(FetchDeductionReportRequest.newBuilder().setDeductionId("nightly-hand-off-deduction-report-status").build());
        Entry item = new Entry(
                reply.getResult().getStatus(),
                reply.getDeduction().getDescription(),
                Text.normalize(reply.getDeduction().getName()),
                reply.getResult().getCorrelationId());
        Map<String, Handoff> registry = Map.of(
                "audit-trail-query", new AuditTrailQueryHandoff(channels),
                "coverage-calculation", new CoverageCalculationHandoff(channels),
                "budget-line-workflow", new BudgetLineWorkflowHandoff(channels));
        for (String kind : registry.keySet()) {
            if (!kind.equals("coverage-calculation")) {
                continue;
            }
            registry.get(kind).write(item);
        }
    }
}
