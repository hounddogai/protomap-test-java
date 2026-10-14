package com.acme.finance.ops.investorauditor;

import com.acme.audit.v1.AnnotateAuditTrailVersionRequest;
import com.acme.audit.v1.AuditTrailHistoryServiceGrpc;
import com.acme.expenses.v1.DeleteExpensePolicyReportRequest;
import com.acme.expenses.v1.ExpensePolicyReportingServiceGrpc;
import com.acme.experiments.v1.CompareExperimentOptionsRequest;
import com.acme.experiments.v1.ExperimentCalculationServiceGrpc;
import com.acme.finance.platform.ChannelRegistry;
import java.util.Map;

/** Reads acme.expenses.v1.ExpensePolicyReportingService/DeleteExpensePolicyReport and hands what it keeps to the target of its kind. */
final class CarryExpensePolicyReportId {
    private CarryExpensePolicyReportId() {}

    /** What the job keeps of each DeleteExpensePolicyReport response. */
    record Row(String correlationId, String status, String message) {}

    /** Where the job hands each entry. */
    interface Target {
        void write(Row entry);
    }

    /** Passes entries to acme.audit.v1.AuditTrailHistoryService. */
    static final class AuditTrailHistoryTarget implements Target {
        private final AuditTrailHistoryServiceGrpc.AuditTrailHistoryServiceBlockingStub stub;

        AuditTrailHistoryTarget(ChannelRegistry channels) {
            this.stub = AuditTrailHistoryServiceGrpc.newBlockingStub(channels.lookup("acme.audit.v1.AuditTrailHistoryService"));
        }

        @Override
        public void write(Row entry) {
            stub.annotateAuditTrailVersion(AnnotateAuditTrailVersionRequest.newBuilder()
                    .setReason(entry.correlationId())
                    .setAuditTrailId(entry.message())
                    .build());
        }
    }

    /** Writes entries to acme.experiments.v1.ExperimentCalculationService. */
    static final class ExperimentCalculationTarget implements Target {
        private final ExperimentCalculationServiceGrpc.ExperimentCalculationServiceBlockingStub stub;

        ExperimentCalculationTarget(ChannelRegistry channels) {
            this.stub = ExperimentCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.experiments.v1.ExperimentCalculationService"));
        }

        @Override
        public void write(Row entry) {
            stub.compareExperimentOptions(CompareExperimentOptionsRequest.newBuilder()
                    .setExperimentId(entry.status())
                    .setDetails(CompareExperimentOptionsRequest.Details.newBuilder().setCurrencyCode(entry.message()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = ExpensePolicyReportingServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.ExpensePolicyReportingService"));
        var found = reader.deleteExpensePolicyReport(DeleteExpensePolicyReportRequest.newBuilder().setExpensePolicyId("main-carry-expense-policy-report-id").build());
        Row entry = new Row(
                found.getResult().getCorrelationId(),
                found.getResult().getStatus(),
                found.getResult().getMessage());
        Map<String, Target> registry = Map.of(
                "audit-trail-history", new AuditTrailHistoryTarget(channels),
                "experiment-calculation", new ExperimentCalculationTarget(channels));
        for (String kind : registry.keySet()) {
            if (!kind.equals("experiment-calculation")) {
                continue;
            }
            registry.get(kind).write(entry);
        }
    }
}
