package com.acme.finance.ops.spendctlreconciler;

import com.acme.concessions.v1.ConcessionStandCalculationServiceGrpc;
import com.acme.concessions.v1.RecalculateConcessionStandsRequest;
import com.acme.expenses.v1.ExpenseReportValidationServiceGrpc;
import com.acme.expenses.v1.GetReceiptRulesRequest;
import com.acme.expenses.v1.PreviewExpenseReportRequest;
import com.acme.expenses.v1.ReceiptValidationServiceGrpc;
import com.acme.experiments.v1.CompareExperimentOptionsRequest;
import com.acme.experiments.v1.ExperimentCalculationServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import java.util.Map;

/** Reads acme.concessions.v1.ConcessionStandCalculationService/RecalculateConcessionStands and hands what it keeps to the target of its kind. */
final class RouteConcessionStandsStatus {
    private RouteConcessionStandsStatus() {}

    /** What the job keeps of each RecalculateConcessionStands response. */
    record Entry(String status, String name, String code, String message) {}

    /** Where the job hands each item. */
    interface Target {
        void deliver(Entry item);
    }

    /** Passes items to acme.expenses.v1.ExpenseReportValidationService. */
    static final class ExpenseReportValidationTarget implements Target {
        private final ExpenseReportValidationServiceGrpc.ExpenseReportValidationServiceBlockingStub stub;

        ExpenseReportValidationTarget(ChannelRegistry channels) {
            this.stub = ExpenseReportValidationServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.ExpenseReportValidationService"));
        }

        @Override
        public void deliver(Entry item) {
            stub.previewExpenseReport(PreviewExpenseReportRequest.newBuilder().setReason(item.name()).build());
        }
    }

    /** Hands items to acme.expenses.v1.ReceiptValidationService. */
    static final class ReceiptValidationTarget implements Target {
        private final ReceiptValidationServiceGrpc.ReceiptValidationServiceBlockingStub stub;

        ReceiptValidationTarget(ChannelRegistry channels) {
            this.stub = ReceiptValidationServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.ReceiptValidationService"));
        }

        @Override
        public void deliver(Entry item) {
            stub.getReceiptRules(GetReceiptRulesRequest.newBuilder().setReceiptId(item.code()).build());
        }
    }

    /** Writes items to acme.experiments.v1.ExperimentCalculationService. */
    static final class ExperimentCalculationTarget implements Target {
        private final ExperimentCalculationServiceGrpc.ExperimentCalculationServiceBlockingStub stub;

        ExperimentCalculationTarget(ChannelRegistry channels) {
            this.stub = ExperimentCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.experiments.v1.ExperimentCalculationService"));
        }

        @Override
        public void deliver(Entry item) {
            stub.compareExperimentOptions(CompareExperimentOptionsRequest.newBuilder()
                    .setReason(item.message())
                    .setDetails(CompareExperimentOptionsRequest.Details.newBuilder().setCurrencyCode(item.code()))
                    .setExperimentId(item.name())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = ConcessionStandCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.concessions.v1.ConcessionStandCalculationService"));
        var got = origin.recalculateConcessionStands(RecalculateConcessionStandsRequest.newBuilder().setReason("current-route-concession-stands-status").build());
        Entry item = new Entry(
                Text.normalize(got.getResult().getStatus()),
                got.getConcessionStand().getName(),
                got.getConcessionStand().getCode(),
                got.getResult().getMessage());
        routeRouteConcessionStandsStatus("expense-report-validation", item, Map.of(
                "expense-report-validation", new ExpenseReportValidationTarget(channels),
                "receipt-validation", new ReceiptValidationTarget(channels),
                "experiment-calculation", new ExperimentCalculationTarget(channels)));
    }

    /** Hands an item to the target registered for its kind. */
    static void routeRouteConcessionStandsStatus(String kind, Entry item, Map<String, Target> registry) {
        Target target = registry.get(kind);
        if (target == null) {
            throw new IllegalStateException("nothing registered for " + kind);
        }
        target.deliver(item);
    }
}
