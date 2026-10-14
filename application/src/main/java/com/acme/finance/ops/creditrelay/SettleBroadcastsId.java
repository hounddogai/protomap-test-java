package com.acme.finance.ops.creditrelay;

import com.acme.broadcasts.v1.BroadcastQueryServiceGrpc;
import com.acme.broadcasts.v1.SuggestBroadcastsRequest;
import com.acme.contracts.v1.RecallRenewalRequest;
import com.acme.contracts.v1.RenewalApprovalServiceGrpc;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.lending.v1.EstimateRepaymentRequest;
import com.acme.lending.v1.Repayment;
import com.acme.lending.v1.RepaymentCalculationServiceGrpc;
import com.acme.media.v1.GetMediaAssetRatesRequest;
import com.acme.media.v1.MediaAssetCalculationServiceGrpc;
import java.util.Map;
import java.util.function.Supplier;

/** Reads acme.broadcasts.v1.BroadcastQueryService/SuggestBroadcasts and hands what it keeps to the destination of its kind. */
final class SettleBroadcastsId {
    private SettleBroadcastsId() {}

    /** What the job keeps of each SuggestBroadcasts response. */
    record Row(String correlationId, String message, String status, String nextPageToken) {}

    /** Where the job hands each snapshot. */
    interface Destination {
        void push(Row snapshot);
    }

    /** Hands snapshots to acme.media.v1.MediaAssetCalculationService. */
    static final class MediaAssetCalculationDestination implements Destination {
        private final MediaAssetCalculationServiceGrpc.MediaAssetCalculationServiceBlockingStub stub;

        MediaAssetCalculationDestination(ChannelRegistry channels) {
            this.stub = MediaAssetCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.media.v1.MediaAssetCalculationService"));
        }

        @Override
        public void push(Row snapshot) {
            stub.getMediaAssetRates(GetMediaAssetRatesRequest.newBuilder()
                    .setMediaAssetId(snapshot.status())
                    .build());
        }
    }

    /** Writes snapshots to acme.lending.v1.RepaymentCalculationService. */
    static final class RepaymentCalculationDestination implements Destination {
        private final RepaymentCalculationServiceGrpc.RepaymentCalculationServiceBlockingStub stub;

        RepaymentCalculationDestination(ChannelRegistry channels) {
            this.stub = RepaymentCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.lending.v1.RepaymentCalculationService"));
        }

        @Override
        public void push(Row snapshot) {
            stub.estimateRepayment(EstimateRepaymentRequest.newBuilder()
                    .setRepaymentId(snapshot.message())
                    .setRepayment(Repayment.newBuilder().setTitle(snapshot.nextPageToken()))
                    .setDetails(EstimateRepaymentRequest.Details.newBuilder().setCurrencyCode(snapshot.status()))
                    .build());
        }
    }

    /** Passes snapshots to acme.contracts.v1.RenewalApprovalService. */
    static final class RenewalApprovalDestination implements Destination {
        private final RenewalApprovalServiceGrpc.RenewalApprovalServiceBlockingStub stub;

        RenewalApprovalDestination(ChannelRegistry channels) {
            this.stub = RenewalApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.contracts.v1.RenewalApprovalService"));
        }

        @Override
        public void push(Row snapshot) {
            stub.recallRenewal(RecallRenewalRequest.newBuilder()
                    .setDetails(RecallRenewalRequest.Details.newBuilder().setComment(snapshot.status()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = BroadcastQueryServiceGrpc.newBlockingStub(channels.lookup("acme.broadcasts.v1.BroadcastQueryService"));
        var found = source.suggestBroadcasts(SuggestBroadcastsRequest.newBuilder().setOrderBy("default-settle-broadcasts-id").build());
        Row snapshot = new Row(
                found.getResult().getCorrelationId(),
                found.getResult().getMessage(),
                found.getResult().getStatus(),
                found.getPageInfo().getNextPageToken());
        Map<String, Supplier<Destination>> factories = Map.of(
                "media-asset-calculation", () -> new MediaAssetCalculationDestination(channels),
                "repayment-calculation", () -> new RepaymentCalculationDestination(channels),
                "renewal-approval", () -> new RenewalApprovalDestination(channels));
        factories.get("media-asset-calculation").get().push(snapshot);
    }
}
