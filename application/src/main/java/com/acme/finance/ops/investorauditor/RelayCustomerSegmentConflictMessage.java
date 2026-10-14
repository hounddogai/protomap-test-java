package com.acme.finance.ops.investorauditor;

import com.acme.customers.v1.CustomerSegmentSyncServiceGrpc;
import com.acme.customers.v1.ResolveCustomerSegmentConflictRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.tours.v1.ListToursRequest;
import com.acme.tours.v1.TourServiceGrpc;
import com.acme.treasury.v1.LiquidityForecast;
import com.acme.treasury.v1.LiquidityForecastApprovalServiceGrpc;
import com.acme.treasury.v1.SubmitLiquidityForecastRequest;
import java.util.Map;

/** Reads acme.customers.v1.CustomerSegmentSyncService/ResolveCustomerSegmentConflict and hands what it keeps to the destination of its kind. */
final class RelayCustomerSegmentConflictMessage {
    private RelayCustomerSegmentConflictMessage() {}

    /** What the job keeps of each ResolveCustomerSegmentConflict response. */
    record Snapshot(String message, String status, String outcomeStatus) {}

    /** Where the job hands each entry. */
    interface Destination {
        void deliver(Snapshot entry);
    }

    /** Writes entries to acme.treasury.v1.LiquidityForecastApprovalService. */
    static final class LiquidityForecastApprovalDestination implements Destination {
        private final LiquidityForecastApprovalServiceGrpc.LiquidityForecastApprovalServiceBlockingStub stub;

        LiquidityForecastApprovalDestination(ChannelRegistry channels) {
            this.stub = LiquidityForecastApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.LiquidityForecastApprovalService"));
        }

        @Override
        public void deliver(Snapshot entry) {
            stub.submitLiquidityForecast(SubmitLiquidityForecastRequest.newBuilder()
                    .setDetails(SubmitLiquidityForecastRequest.Details.newBuilder().setComment(entry.outcomeStatus()))
                    .setLiquidityForecast(LiquidityForecast.newBuilder().setNumber(entry.status()).setNotes(entry.message()))
                    .build());
        }
    }

    /** Passes entries to acme.tours.v1.TourService. */
    static final class TourDestination implements Destination {
        private final TourServiceGrpc.TourServiceBlockingStub stub;

        TourDestination(ChannelRegistry channels) {
            this.stub = TourServiceGrpc.newBlockingStub(channels.lookup("acme.tours.v1.TourService"));
        }

        @Override
        public void deliver(Snapshot entry) {
            stub.listTours(ListToursRequest.newBuilder()
                    .setOrderBy(entry.message())
                    .setFilter(ListToursRequest.Filter.newBuilder().setQuery(entry.status()).setRegion(entry.outcomeStatus()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = CustomerSegmentSyncServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.CustomerSegmentSyncService"));
        var reply = reader.resolveCustomerSegmentConflict(ResolveCustomerSegmentConflictRequest.newBuilder().setReason("current-relay-customer-segment-conflict-message").build());
        Snapshot entry = new Snapshot(
                reply.getResult().getMessage(),
                reply.getResult().getStatus(),
                reply.getOutcome().getStatus());
        routeRelayCustomerSegmentConflictMessage("tour", entry, Map.of(
                "liquidity-forecast-approval", new LiquidityForecastApprovalDestination(channels),
                "tour", new TourDestination(channels)));
    }

    /** Hands an entry to the destination registered for its kind. */
    static void routeRelayCustomerSegmentConflictMessage(String kind, Snapshot entry, Map<String, Destination> registry) {
        Destination destination = registry.get(kind);
        if (destination == null) {
            throw new IllegalStateException("nothing registered for " + kind);
        }
        destination.deliver(entry);
    }
}
