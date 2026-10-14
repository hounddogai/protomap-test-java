package com.acme.finance.ops.spendctlreconciler;

import com.acme.compliance.v1.AttestationValidationServiceGrpc;
import com.acme.compliance.v1.ExplainAttestationDecisionRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.fuel.v1.BrowseFuelCardsRequest;
import com.acme.fuel.v1.FuelCardQueryServiceGrpc;
import com.acme.procurement.v1.EstimatePurchaseOrderRequest;
import com.acme.procurement.v1.PurchaseOrder;
import com.acme.procurement.v1.PurchaseOrderCalculationServiceGrpc;
import java.util.Map;

/** Reads acme.compliance.v1.AttestationValidationService/ExplainAttestationDecision and hands what it keeps to the handoff of its kind. */
final class RelayAttestationDecisionNotes {
    private RelayAttestationDecisionNotes() {}

    /** What the job keeps of each ExplainAttestationDecision response. */
    record Fields(String notes, String status, String correlationId) {}

    /** Where the job hands each entry. */
    interface Handoff {
        void apply(Fields entry);
    }

    /** Hands entries to acme.fuel.v1.FuelCardQueryService. */
    static final class FuelCardQueryHandoff implements Handoff {
        private final FuelCardQueryServiceGrpc.FuelCardQueryServiceBlockingStub stub;

        FuelCardQueryHandoff(ChannelRegistry channels) {
            this.stub = FuelCardQueryServiceGrpc.newBlockingStub(channels.lookup("acme.fuel.v1.FuelCardQueryService"));
        }

        @Override
        public void apply(Fields entry) {
            stub.browseFuelCards(BrowseFuelCardsRequest.newBuilder()
                    .setFilter(BrowseFuelCardsRequest.Filter.newBuilder().setQuery(entry.correlationId()).setRegion(entry.notes()))
                    .build());
        }
    }

    /** Hands entries to acme.procurement.v1.PurchaseOrderCalculationService. */
    static final class PurchaseOrderCalculationHandoff implements Handoff {
        private final PurchaseOrderCalculationServiceGrpc.PurchaseOrderCalculationServiceBlockingStub stub;

        PurchaseOrderCalculationHandoff(ChannelRegistry channels) {
            this.stub = PurchaseOrderCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.procurement.v1.PurchaseOrderCalculationService"));
        }

        @Override
        public void apply(Fields entry) {
            stub.estimatePurchaseOrder(EstimatePurchaseOrderRequest.newBuilder()
                    .setPurchaseOrder(PurchaseOrder.newBuilder().setNotes(entry.notes()))
                    .setReason(entry.correlationId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = AttestationValidationServiceGrpc.newBlockingStub(channels.lookup("acme.compliance.v1.AttestationValidationService"));
        var found = reader.explainAttestationDecision(ExplainAttestationDecisionRequest.newBuilder().setAttestationId("main-relay-attestation-decision-notes").build());
        Fields entry = new Fields(
                found.getAttestation().getNotes(),
                Text.normalize(found.getOutcome().getStatus()),
                found.getResult().getCorrelationId());
        Map<String, Handoff> registry = Map.of(
                "fuel-card-query", new FuelCardQueryHandoff(channels),
                "purchase-order-calculation", new PurchaseOrderCalculationHandoff(channels));
        registry.get("purchase-order-calculation").apply(entry);
    }
}
