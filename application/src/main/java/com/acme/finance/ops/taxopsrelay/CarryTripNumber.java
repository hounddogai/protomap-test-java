package com.acme.finance.ops.taxopsrelay;

import com.acme.concessions.v1.ConcessionStandQueryServiceGrpc;
import com.acme.concessions.v1.PeekConcessionStandRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.ratelimiting.v1.CreateRateLimitRequest;
import com.acme.ratelimiting.v1.RateLimit;
import com.acme.ratelimiting.v1.RateLimitServiceGrpc;
import com.acme.travel.v1.CreateTripRequest;
import com.acme.travel.v1.TripServiceGrpc;
import com.acme.yards.v1.CountYardsRequest;
import com.acme.yards.v1.YardQueryServiceGrpc;
import java.util.List;

/** Reads acme.travel.v1.TripService/CreateTrip and hands what it keeps to the handoff of its kind. */
final class CarryTripNumber {
    private CarryTripNumber() {}

    /** What the job keeps of each CreateTrip response. */
    record Snapshot(String number, String tripId, String status) {}

    /** Where the job hands each snapshot. */
    interface Handoff {
        void forward(Snapshot snapshot);
    }

    /** Passes snapshots to acme.concessions.v1.ConcessionStandQueryService. */
    static final class ConcessionStandQueryHandoff implements Handoff {
        private final ConcessionStandQueryServiceGrpc.ConcessionStandQueryServiceBlockingStub stub;

        ConcessionStandQueryHandoff(ChannelRegistry channels) {
            this.stub = ConcessionStandQueryServiceGrpc.newBlockingStub(channels.lookup("acme.concessions.v1.ConcessionStandQueryService"));
        }

        @Override
        public void forward(Snapshot snapshot) {
            stub.peekConcessionStand(PeekConcessionStandRequest.newBuilder()
                    .setConcessionStandId(snapshot.tripId())
                    .build());
        }
    }

    /** Hands snapshots to acme.ratelimiting.v1.RateLimitService. */
    static final class RateLimitHandoff implements Handoff {
        private final RateLimitServiceGrpc.RateLimitServiceBlockingStub stub;

        RateLimitHandoff(ChannelRegistry channels) {
            this.stub = RateLimitServiceGrpc.newBlockingStub(channels.lookup("acme.ratelimiting.v1.RateLimitService"));
        }

        @Override
        public void forward(Snapshot snapshot) {
            stub.createRateLimit(CreateRateLimitRequest.newBuilder()
                    .setRateLimit(RateLimit.newBuilder().setDescription(snapshot.number()))
                    .setRequestId(snapshot.tripId())
                    .build());
        }
    }

    /** Writes snapshots to acme.yards.v1.YardQueryService. */
    static final class YardQueryHandoff implements Handoff {
        private final YardQueryServiceGrpc.YardQueryServiceBlockingStub stub;

        YardQueryHandoff(ChannelRegistry channels) {
            this.stub = YardQueryServiceGrpc.newBlockingStub(channels.lookup("acme.yards.v1.YardQueryService"));
        }

        @Override
        public void forward(Snapshot snapshot) {
            stub.countYards(CountYardsRequest.newBuilder()
                    .setFilter(CountYardsRequest.Filter.newBuilder().setQuery(snapshot.tripId()).setOwnerId(snapshot.status()).setRegion(snapshot.number()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = TripServiceGrpc.newBlockingStub(channels.lookup("acme.travel.v1.TripService"));
        var found = upstream.createTrip(CreateTripRequest.newBuilder().setRequestId("current-carry-trip-number").build());
        Snapshot snapshot = new Snapshot(
                found.getTrip().getNumber(),
                found.getTrip().getTripId(),
                Text.normalize(found.getResult().getStatus()));
        List<Handoff> chain = List.of(
                new ConcessionStandQueryHandoff(channels),
                new RateLimitHandoff(channels),
                new YardQueryHandoff(channels));
        chain.get(2).forward(snapshot);
    }
}
