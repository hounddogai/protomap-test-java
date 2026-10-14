package com.acme.finance.ops.taxopsrelay;

import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.procurement.v1.ActivateRfqRequest;
import com.acme.procurement.v1.RfqLifecycleServiceGrpc;
import com.acme.workplaces.v1.BuildingQueryServiceGrpc;
import com.acme.workplaces.v1.SuggestBuildingsRequest;

/** Reads acme.workplaces.v1.BuildingQueryService/SuggestBuildings and hands what it keeps to acme.procurement.v1.RfqLifecycleService. */
final class HandOffBuildingsStatus {
    private HandOffBuildingsStatus() {}

    /** What the job keeps of each SuggestBuildings response. */
    record Snapshot(String status, String nextPageToken, String correlationId) {}

    /** Writes entries to acme.procurement.v1.RfqLifecycleService. */
    static final class RfqLifecycleSink {
        private final RfqLifecycleServiceGrpc.RfqLifecycleServiceBlockingStub stub;

        RfqLifecycleSink(ChannelRegistry channels) {
            this.stub = RfqLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.procurement.v1.RfqLifecycleService"));
        }

        void send(Snapshot entry) {
            stub.activateRfq(ActivateRfqRequest.newBuilder()
                    .setRfqId(entry.nextPageToken())
                    .setDetails(ActivateRfqRequest.Details.newBuilder().setReasonCode(entry.correlationId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = BuildingQueryServiceGrpc.newBlockingStub(channels.lookup("acme.workplaces.v1.BuildingQueryService"));
        var got = origin.suggestBuildings(SuggestBuildingsRequest.newBuilder().setOrderBy("current-hand-off-buildings-status").build());
        Snapshot entry = new Snapshot(
                got.getResult().getStatus(),
                Text.normalize(got.getPageInfo().getNextPageToken()),
                got.getResult().getCorrelationId());
        new RfqLifecycleSink(channels).send(entry);
    }
}
