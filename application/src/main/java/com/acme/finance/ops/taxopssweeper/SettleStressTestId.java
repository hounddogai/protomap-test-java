package com.acme.finance.ops.taxopssweeper;

import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.fuel.v1.FuelCardQueryServiceGrpc;
import com.acme.fuel.v1.SuggestFuelCardsRequest;
import com.acme.payroll.v1.CancelPayRunWorkflowRequest;
import com.acme.payroll.v1.PayRun;
import com.acme.payroll.v1.PayRunWorkflowServiceGrpc;
import com.acme.risk.v1.StressTestLifecycleServiceGrpc;
import com.acme.risk.v1.TerminateStressTestRequest;
import java.util.Map;

/** Reads acme.risk.v1.StressTestLifecycleService/TerminateStressTest and hands what it keeps to the writer of its kind. */
final class SettleStressTestId {
    private SettleStressTestId() {}

    /** What the job keeps of each TerminateStressTest response. */
    record Entry(String correlationId, String status, String number, String referenceId) {}

    /** Where the job hands each item. */
    interface Writer {
        void deliver(Entry item);
    }

    /** Sends items to acme.payroll.v1.PayRunWorkflowService. */
    static final class PayRunWorkflowWriter implements Writer {
        private final PayRunWorkflowServiceGrpc.PayRunWorkflowServiceBlockingStub stub;

        PayRunWorkflowWriter(ChannelRegistry channels) {
            this.stub = PayRunWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.payroll.v1.PayRunWorkflowService"));
        }

        @Override
        public void deliver(Entry item) {
            stub.cancelPayRunWorkflow(CancelPayRunWorkflowRequest.newBuilder()
                    .setDetails(CancelPayRunWorkflowRequest.Details.newBuilder().setInitiatedBy(item.status()))
                    .setPayRun(PayRun.newBuilder().setPayRunId(item.correlationId()))
                    .build());
        }
    }

    /** Writes items to acme.fuel.v1.FuelCardQueryService. */
    static final class FuelCardQueryWriter implements Writer {
        private final FuelCardQueryServiceGrpc.FuelCardQueryServiceBlockingStub stub;

        FuelCardQueryWriter(ChannelRegistry channels) {
            this.stub = FuelCardQueryServiceGrpc.newBlockingStub(channels.lookup("acme.fuel.v1.FuelCardQueryService"));
        }

        @Override
        public void deliver(Entry item) {
            stub.suggestFuelCards(SuggestFuelCardsRequest.newBuilder()
                    .setFilter(SuggestFuelCardsRequest.Filter.newBuilder().setOwnerId(item.correlationId()).setRegion(item.status()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = StressTestLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.risk.v1.StressTestLifecycleService"));
        var found = source.terminateStressTest(TerminateStressTestRequest.newBuilder().setStressTestId("current-settle-stress-test-id").build());
        Entry item = new Entry(
                found.getResult().getCorrelationId(),
                Text.normalize(found.getResult().getStatus()),
                found.getStressTest().getNumber(),
                Text.normalize(found.getOutcome().getReferenceId()));
        Map<String, Writer> registry = Map.of(
                "pay-run-workflow", new PayRunWorkflowWriter(channels),
                "fuel-card-query", new FuelCardQueryWriter(channels));
        registry.get("fuel-card-query").deliver(item);
    }
}
