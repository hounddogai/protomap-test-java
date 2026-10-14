package com.acme.finance.ops.cashmgmtsync;

import com.acme.assets.v1.DisposalReportingServiceGrpc;
import com.acme.assets.v1.ScheduleDisposalReportRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.giftcards.v1.GiftCardQueryServiceGrpc;
import com.acme.giftcards.v1.ResolveGiftCardsRequest;

/** Reads acme.giftcards.v1.GiftCardQueryService/ResolveGiftCards and hands what it keeps to acme.assets.v1.DisposalReportingService. */
final class CarryGiftCardsToken {
    private CarryGiftCardsToken() {}

    /** What the job keeps of each ResolveGiftCards response. */
    record Snapshot(String nextPageToken, String correlationId, String message) {}

    /** Passes rows to acme.assets.v1.DisposalReportingService. */
    static final class DisposalReportingHandoff {
        private final DisposalReportingServiceGrpc.DisposalReportingServiceBlockingStub stub;

        DisposalReportingHandoff(ChannelRegistry channels) {
            this.stub = DisposalReportingServiceGrpc.newBlockingStub(channels.lookup("acme.assets.v1.DisposalReportingService"));
        }

        void apply(Snapshot row) {
            stub.scheduleDisposalReport(ScheduleDisposalReportRequest.newBuilder()
                    .setDisposalId(row.correlationId())
                    .setReason(row.message())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = GiftCardQueryServiceGrpc.newBlockingStub(channels.lookup("acme.giftcards.v1.GiftCardQueryService"));
        var found = source.resolveGiftCards(ResolveGiftCardsRequest.newBuilder().build());
        Snapshot row = new Snapshot(
                found.getPageInfo().getNextPageToken(),
                Text.normalize(found.getResult().getCorrelationId()),
                found.getResult().getMessage());
        new DisposalReportingHandoff(channels).apply(row);
    }
}
