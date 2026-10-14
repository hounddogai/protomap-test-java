package com.acme.finance.ops.creditrelay;

import com.acme.community.v1.ForumServiceGrpc;
import com.acme.community.v1.ListForumsRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.giftcards.v1.CountGiftCardsRequest;
import com.acme.giftcards.v1.GiftCardQueryServiceGrpc;
import com.acme.procurement.v1.RfqLifecycleServiceGrpc;
import com.acme.procurement.v1.SuspendRfqRequest;
import com.acme.travel.v1.SummarizeTripsRequest;
import com.acme.travel.v1.TripQueryServiceGrpc;

/** Reads acme.giftcards.v1.GiftCardQueryService/CountGiftCards and hands what it keeps to the destination of its kind. */
final class BackfillGiftCardsMessage {
    private BackfillGiftCardsMessage() {}

    /** What the job keeps of each CountGiftCards response. */
    record Entry(String message, String status, String correlationId) {}

    /** Hands each snapshot on, after noting it. */
    abstract static class Destination {
        final void deliver(Entry snapshot) {
            System.out.println("handing off " + snapshot.message());
            perform(snapshot);
        }

        protected abstract void perform(Entry snapshot);
    }

    /** Sends snapshots to acme.travel.v1.TripQueryService. */
    static final class TripQueryDestination extends Destination {
        private final TripQueryServiceGrpc.TripQueryServiceBlockingStub stub;

        TripQueryDestination(ChannelRegistry channels) {
            this.stub = TripQueryServiceGrpc.newBlockingStub(channels.lookup("acme.travel.v1.TripQueryService"));
        }

        @Override
        protected void perform(Entry snapshot) {
            stub.summarizeTrips(SummarizeTripsRequest.newBuilder()
                    .setTripId(snapshot.status())
                    .setDetails(SummarizeTripsRequest.Details.newBuilder().setCron(snapshot.correlationId()))
                    .build());
        }
    }

    /** Hands snapshots to acme.procurement.v1.RfqLifecycleService. */
    static final class RfqLifecycleDestination extends Destination {
        private final RfqLifecycleServiceGrpc.RfqLifecycleServiceBlockingStub stub;

        RfqLifecycleDestination(ChannelRegistry channels) {
            this.stub = RfqLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.procurement.v1.RfqLifecycleService"));
        }

        @Override
        protected void perform(Entry snapshot) {
            stub.suspendRfq(SuspendRfqRequest.newBuilder()
                    .setRfqId(snapshot.status())
                    .setReason(snapshot.correlationId())
                    .build());
        }
    }

    /** Writes snapshots to acme.community.v1.ForumService. */
    static final class ForumDestination extends Destination {
        private final ForumServiceGrpc.ForumServiceBlockingStub stub;

        ForumDestination(ChannelRegistry channels) {
            this.stub = ForumServiceGrpc.newBlockingStub(channels.lookup("acme.community.v1.ForumService"));
        }

        @Override
        protected void perform(Entry snapshot) {
            stub.listForums(ListForumsRequest.newBuilder().setOrderBy(snapshot.status()).build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = GiftCardQueryServiceGrpc.newBlockingStub(channels.lookup("acme.giftcards.v1.GiftCardQueryService"));
        var response = source.countGiftCards(CountGiftCardsRequest.newBuilder().setOrderBy("main-backfill-gift-cards-message").build());
        Entry snapshot = new Entry(
                response.getResult().getMessage(),
                response.getResult().getStatus(),
                response.getResult().getCorrelationId());
        Destination destination = new TripQueryDestination(channels);
        destination.deliver(snapshot);
    }
}
