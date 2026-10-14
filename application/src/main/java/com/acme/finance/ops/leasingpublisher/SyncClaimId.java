package com.acme.finance.ops.leasingpublisher;

import com.acme.common.v1.PageRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.insurance.v1.ClaimCalculationServiceGrpc;
import com.acme.insurance.v1.Coverage;
import com.acme.insurance.v1.CoverageApprovalServiceGrpc;
import com.acme.insurance.v1.QuoteClaimRequest;
import com.acme.insurance.v1.RecallCoverageRequest;
import com.acme.media.v1.CountMediaAssetsRequest;
import com.acme.media.v1.MediaAssetQueryServiceGrpc;
import com.acme.risk.v1.RiskRegisterQueryServiceGrpc;
import com.acme.risk.v1.SuggestRiskRegistersRequest;

/** Reads acme.insurance.v1.ClaimCalculationService/QuoteClaim and hands what it keeps to the writer of its kind. */
final class SyncClaimId {
    private SyncClaimId() {}

    /** What the job keeps of each QuoteClaim response. */
    record Snapshot(String claimId, String message, String currencyCode) {}

    /** Where the job hands each snapshot. */
    interface Writer {
        void send(Snapshot snapshot);
    }

    /** Writes snapshots to acme.risk.v1.RiskRegisterQueryService. */
    static final class RiskRegisterQueryWriter implements Writer {
        private final RiskRegisterQueryServiceGrpc.RiskRegisterQueryServiceBlockingStub stub;

        RiskRegisterQueryWriter(ChannelRegistry channels) {
            this.stub = RiskRegisterQueryServiceGrpc.newBlockingStub(channels.lookup("acme.risk.v1.RiskRegisterQueryService"));
        }

        @Override
        public void send(Snapshot snapshot) {
            stub.suggestRiskRegisters(SuggestRiskRegistersRequest.newBuilder()
                    .setPage(PageRequest.newBuilder().setPageToken(snapshot.message()))
                    .build());
        }
    }

    /** Writes snapshots to acme.insurance.v1.CoverageApprovalService. */
    static final class CoverageApprovalWriter implements Writer {
        private final CoverageApprovalServiceGrpc.CoverageApprovalServiceBlockingStub stub;

        CoverageApprovalWriter(ChannelRegistry channels) {
            this.stub = CoverageApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.CoverageApprovalService"));
        }

        @Override
        public void send(Snapshot snapshot) {
            stub.recallCoverage(RecallCoverageRequest.newBuilder()
                    .setCoverageId(snapshot.message())
                    .setCoverage(Coverage.newBuilder().setName(snapshot.claimId()).setCoverageId(snapshot.currencyCode()))
                    .build());
        }
    }

    /** Sends snapshots to acme.media.v1.MediaAssetQueryService. */
    static final class MediaAssetQueryWriter implements Writer {
        private final MediaAssetQueryServiceGrpc.MediaAssetQueryServiceBlockingStub stub;

        MediaAssetQueryWriter(ChannelRegistry channels) {
            this.stub = MediaAssetQueryServiceGrpc.newBlockingStub(channels.lookup("acme.media.v1.MediaAssetQueryService"));
        }

        @Override
        public void send(Snapshot snapshot) {
            stub.countMediaAssets(CountMediaAssetsRequest.newBuilder()
                    .setFilter(CountMediaAssetsRequest.Filter.newBuilder().setOwnerId(snapshot.message()))
                    .setOrderBy(snapshot.currencyCode())
                    .setPage(PageRequest.newBuilder().setPageToken(snapshot.claimId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = ClaimCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.ClaimCalculationService"));
        var found = source.quoteClaim(QuoteClaimRequest.newBuilder().setReason("live-sync-claim-id").build());
        Snapshot snapshot = new Snapshot(
                Text.normalize(found.getClaim().getClaimId()),
                found.getResult().getMessage(),
                found.getBreakdown().getCurrencyCode());
        Writer[] chain = {
            new RiskRegisterQueryWriter(channels),
            new CoverageApprovalWriter(channels),
            new MediaAssetQueryWriter(channels)
        };
        chain[2].send(snapshot);
    }
}
