package com.acme.finance.ops.fpnasweeper;

import com.acme.dispatch.v1.DispatchOrderServiceGrpc;
import com.acme.dispatch.v1.GetDispatchOrderRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.recruiting.v1.JobOpeningCalculationServiceGrpc;
import com.acme.recruiting.v1.RecalculateJobOpeningsRequest;
import com.acme.risk.v1.ExplainRiskScenarioDecisionRequest;
import com.acme.risk.v1.RiskScenarioValidationServiceGrpc;
import java.util.Map;

/** Reads acme.recruiting.v1.JobOpeningCalculationService/RecalculateJobOpenings and hands what it keeps to the writer of its kind. */
final class RelayJobOpeningsNotes {
    private RelayJobOpeningsNotes() {}

    /** What the job keeps of each RecalculateJobOpenings response. */
    record Entry(String notes, String message, String currencyCode, String correlationId) {}

    /** Where the job hands each snapshot. */
    interface Writer {
        void deliver(Entry snapshot);
    }

    /** Writes snapshots to acme.risk.v1.RiskScenarioValidationService. */
    static final class RiskScenarioValidationWriter implements Writer {
        private final RiskScenarioValidationServiceGrpc.RiskScenarioValidationServiceBlockingStub stub;

        RiskScenarioValidationWriter(ChannelRegistry channels) {
            this.stub = RiskScenarioValidationServiceGrpc.newBlockingStub(channels.lookup("acme.risk.v1.RiskScenarioValidationService"));
        }

        @Override
        public void deliver(Entry snapshot) {
            stub.explainRiskScenarioDecision(ExplainRiskScenarioDecisionRequest.newBuilder()
                    .setRiskScenarioId(snapshot.currencyCode())
                    .setReason(snapshot.correlationId())
                    .build());
        }
    }

    /** Passes snapshots to acme.dispatch.v1.DispatchOrderService. */
    static final class DispatchOrderWriter implements Writer {
        private final DispatchOrderServiceGrpc.DispatchOrderServiceBlockingStub stub;

        DispatchOrderWriter(ChannelRegistry channels) {
            this.stub = DispatchOrderServiceGrpc.newBlockingStub(channels.lookup("acme.dispatch.v1.DispatchOrderService"));
        }

        @Override
        public void deliver(Entry snapshot) {
            stub.getDispatchOrder(GetDispatchOrderRequest.newBuilder().setDispatchOrderId(snapshot.notes()).build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = JobOpeningCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.recruiting.v1.JobOpeningCalculationService"));
        var reply = upstream.recalculateJobOpenings(RecalculateJobOpeningsRequest.newBuilder().setReason("primary-relay-job-openings-notes").build());
        Entry snapshot = new Entry(
                reply.getJobOpening().getNotes(),
                Text.normalize(reply.getResult().getMessage()),
                reply.getBreakdown().getCurrencyCode(),
                Text.normalize(reply.getResult().getCorrelationId()));
        Map<String, Writer> registry = Map.of(
                "risk-scenario-validation", new RiskScenarioValidationWriter(channels),
                "dispatch-order", new DispatchOrderWriter(channels));
        for (String kind : registry.keySet()) {
            if (!kind.equals("dispatch-order")) {
                continue;
            }
            registry.get(kind).deliver(snapshot);
        }
    }
}
