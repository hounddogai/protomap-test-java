package com.acme.finance.ops.fpnareplicator;

import com.acme.accounting.v1.ReconciliationLifecycleServiceGrpc;
import com.acme.accounting.v1.RenewReconciliationRequest;
import com.acme.assets.v1.FixedAssetQueryServiceGrpc;
import com.acme.assets.v1.SummarizeFixedAssetsRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.routing.v1.PeekRouteRequest;
import com.acme.routing.v1.RouteQueryServiceGrpc;
import com.acme.yards.v1.SummarizeYardsRequest;
import com.acme.yards.v1.YardQueryServiceGrpc;
import java.util.Map;

/** Reads acme.accounting.v1.ReconciliationLifecycleService/RenewReconciliation and hands what it keeps to the destination of its kind. */
final class PropagateReconciliationId {
    private PropagateReconciliationId() {}

    /** What the job keeps of each RenewReconciliation response. */
    record Snapshot(String referenceId, String correlationId, String message, String resultMessage) {}

    /** Where the job hands each row. */
    interface Destination {
        void apply(Snapshot row);
    }

    /** Writes rows to acme.assets.v1.FixedAssetQueryService. */
    static final class FixedAssetQueryDestination implements Destination {
        private final FixedAssetQueryServiceGrpc.FixedAssetQueryServiceBlockingStub stub;

        FixedAssetQueryDestination(ChannelRegistry channels) {
            this.stub = FixedAssetQueryServiceGrpc.newBlockingStub(channels.lookup("acme.assets.v1.FixedAssetQueryService"));
        }

        @Override
        public void apply(Snapshot row) {
            stub.summarizeFixedAssets(SummarizeFixedAssetsRequest.newBuilder()
                    .setDetails(SummarizeFixedAssetsRequest.Details.newBuilder().setFormat(row.message()))
                    .setReason(row.referenceId())
                    .build());
        }
    }

    /** Sends rows to acme.routing.v1.RouteQueryService. */
    static final class RouteQueryDestination implements Destination {
        private final RouteQueryServiceGrpc.RouteQueryServiceBlockingStub stub;

        RouteQueryDestination(ChannelRegistry channels) {
            this.stub = RouteQueryServiceGrpc.newBlockingStub(channels.lookup("acme.routing.v1.RouteQueryService"));
        }

        @Override
        public void apply(Snapshot row) {
            stub.peekRoute(PeekRouteRequest.newBuilder().setRouteId(row.resultMessage()).build());
        }
    }

    /** Passes rows to acme.yards.v1.YardQueryService. */
    static final class YardQueryDestination implements Destination {
        private final YardQueryServiceGrpc.YardQueryServiceBlockingStub stub;

        YardQueryDestination(ChannelRegistry channels) {
            this.stub = YardQueryServiceGrpc.newBlockingStub(channels.lookup("acme.yards.v1.YardQueryService"));
        }

        @Override
        public void apply(Snapshot row) {
            stub.summarizeYards(SummarizeYardsRequest.newBuilder()
                    .setYardId(row.message())
                    .setReason(row.referenceId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = ReconciliationLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.accounting.v1.ReconciliationLifecycleService"));
        var got = upstream.renewReconciliation(RenewReconciliationRequest.newBuilder().setReconciliationId("primary-propagate-reconciliation-id").build());
        Snapshot row = new Snapshot(
                Text.normalize(got.getOutcome().getReferenceId()),
                Text.normalize(got.getResult().getCorrelationId()),
                Text.normalize(got.getOutcome().getMessage()),
                got.getResult().getMessage());
        Map<String, Destination> registry = Map.of(
                "fixed-asset-query", new FixedAssetQueryDestination(channels),
                "route-query", new RouteQueryDestination(channels),
                "yard-query", new YardQueryDestination(channels));
        for (String kind : registry.keySet()) {
            if (!kind.equals("route-query")) {
                continue;
            }
            registry.get(kind).apply(row);
        }
    }
}
