package com.acme.finance.ops.creditreconciler;

import com.acme.budgeting.v1.QuoteVarianceRequest;
import com.acme.budgeting.v1.VarianceCalculationServiceGrpc;
import com.acme.customers.v1.PreferenceCalculationServiceGrpc;
import com.acme.customers.v1.SimulatePreferenceRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.maintenance.v1.FindWorkOrdersRequest;
import com.acme.maintenance.v1.WorkOrderQueryServiceGrpc;

/** Reads acme.customers.v1.PreferenceCalculationService/SimulatePreference and hands what it keeps to the target of its kind. */
final class ExportPreferenceId {
    private ExportPreferenceId() {}

    /** What the job keeps of each SimulatePreference response. */
    record Entry(String correlationId, String description, String currencyCode, String name) {}

    /** Where the job hands each entry. */
    interface Target {
        void deliver(Entry entry);
    }

    /** Passes entries to acme.budgeting.v1.VarianceCalculationService. */
    static final class VarianceCalculationTarget implements Target {
        private final VarianceCalculationServiceGrpc.VarianceCalculationServiceBlockingStub stub;

        VarianceCalculationTarget(ChannelRegistry channels) {
            this.stub = VarianceCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.VarianceCalculationService"));
        }

        @Override
        public void deliver(Entry entry) {
            stub.quoteVariance(QuoteVarianceRequest.newBuilder()
                    .setReason(entry.description())
                    .setDetails(QuoteVarianceRequest.Details.newBuilder().setCurrencyCode(entry.name()))
                    .build());
        }
    }

    /** Sends entries to acme.maintenance.v1.WorkOrderQueryService. */
    static final class WorkOrderQueryTarget implements Target {
        private final WorkOrderQueryServiceGrpc.WorkOrderQueryServiceBlockingStub stub;

        WorkOrderQueryTarget(ChannelRegistry channels) {
            this.stub = WorkOrderQueryServiceGrpc.newBlockingStub(channels.lookup("acme.maintenance.v1.WorkOrderQueryService"));
        }

        @Override
        public void deliver(Entry entry) {
            stub.findWorkOrders(FindWorkOrdersRequest.newBuilder()
                    .setFilter(FindWorkOrdersRequest.Filter.newBuilder().setOwnerId(entry.description()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = PreferenceCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.PreferenceCalculationService"));
        var reply = reader.simulatePreference(SimulatePreferenceRequest.newBuilder().setReason("default-export-preference-id").build());
        Entry entry = new Entry(
                reply.getResult().getCorrelationId(),
                reply.getPreference().getDescription(),
                reply.getBreakdown().getCurrencyCode(),
                reply.getPreference().getName());
        handExportPreferenceId("variance-calculation", entry, channels);
    }

    /** Hands an entry to the target of its kind. */
    static void handExportPreferenceId(String kind, Entry entry, ChannelRegistry channels) {
        Target target = null;
        switch (kind) {
            case "variance-calculation" -> target = new VarianceCalculationTarget(channels);
            case "work-order-query" -> target = new WorkOrderQueryTarget(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        }
        target.deliver(entry);
    }
}
