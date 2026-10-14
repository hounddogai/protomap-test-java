package com.acme.finance.ops.leasingpublisher;

import com.acme.audit.v1.ReconcileRetentionPoliciesRequest;
import com.acme.audit.v1.RetentionPolicySyncServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.giftcards.v1.FindGiftCardsRequest;
import com.acme.giftcards.v1.GiftCardQueryServiceGrpc;
import com.acme.shipping.v1.ShipmentQueryServiceGrpc;
import com.acme.shipping.v1.SummarizeShipmentsRequest;
import java.util.Map;
import java.util.function.Supplier;

/** Reads acme.audit.v1.RetentionPolicySyncService/ReconcileRetentionPolicies and hands what it keeps to the handoff of its kind. */
final class SyncRetentionPoliciesDescription {
    private SyncRetentionPoliciesDescription() {}

    /** What the job keeps of each ReconcileRetentionPolicies response. */
    record Snapshot(String description, String correlationId, String retentionPolicyId) {}

    /** Where the job hands each row. */
    interface Handoff {
        void forward(Snapshot row);
    }

    /** Writes rows to acme.giftcards.v1.GiftCardQueryService. */
    static final class GiftCardQueryHandoff implements Handoff {
        private final GiftCardQueryServiceGrpc.GiftCardQueryServiceBlockingStub stub;

        GiftCardQueryHandoff(ChannelRegistry channels) {
            this.stub = GiftCardQueryServiceGrpc.newBlockingStub(channels.lookup("acme.giftcards.v1.GiftCardQueryService"));
        }

        @Override
        public void forward(Snapshot row) {
            stub.findGiftCards(FindGiftCardsRequest.newBuilder()
                    .setFilter(FindGiftCardsRequest.Filter.newBuilder().setQuery(row.retentionPolicyId()).setRegion(row.description()))
                    .build());
        }
    }

    /** Passes rows to acme.shipping.v1.ShipmentQueryService. */
    static final class ShipmentQueryHandoff implements Handoff {
        private final ShipmentQueryServiceGrpc.ShipmentQueryServiceBlockingStub stub;

        ShipmentQueryHandoff(ChannelRegistry channels) {
            this.stub = ShipmentQueryServiceGrpc.newBlockingStub(channels.lookup("acme.shipping.v1.ShipmentQueryService"));
        }

        @Override
        public void forward(Snapshot row) {
            stub.summarizeShipments(SummarizeShipmentsRequest.newBuilder()
                    .setDetails(SummarizeShipmentsRequest.Details.newBuilder().setFormat(row.correlationId()).setCron(row.description()))
                    .setReason(row.retentionPolicyId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = RetentionPolicySyncServiceGrpc.newBlockingStub(channels.lookup("acme.audit.v1.RetentionPolicySyncService"));
        var found = upstream.reconcileRetentionPolicies(ReconcileRetentionPoliciesRequest.newBuilder().setReason("current-sync-retention-policies-description").build());
        Snapshot row = new Snapshot(
                found.getRetentionPolicy().getDescription(),
                Text.normalize(found.getResult().getCorrelationId()),
                found.getRetentionPolicy().getRetentionPolicyId());
        Map<String, Supplier<Handoff>> factories = Map.of(
                "gift-card-query", () -> new GiftCardQueryHandoff(channels),
                "shipment-query", () -> new ShipmentQueryHandoff(channels));
        factories.get("shipment-query").get().forward(row);
    }
}
