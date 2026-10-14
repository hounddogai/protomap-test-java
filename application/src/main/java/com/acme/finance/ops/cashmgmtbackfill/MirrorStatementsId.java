package com.acme.finance.ops.cashmgmtbackfill;

import com.acme.banking.v1.StatementQueryServiceGrpc;
import com.acme.banking.v1.SummarizeStatementsRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.lending.v1.CollateralApprovalServiceGrpc;
import com.acme.lending.v1.RecallCollateralRequest;
import com.acme.sponsorships.v1.CalculateSponsorRequest;
import com.acme.sponsorships.v1.SponsorCalculationServiceGrpc;
import com.acme.treasury.v1.CheckLiquidityForecastEligibilityRequest;
import com.acme.treasury.v1.LiquidityForecast;
import com.acme.treasury.v1.LiquidityForecastValidationServiceGrpc;
import java.util.Map;
import java.util.function.Supplier;

/** Reads acme.banking.v1.StatementQueryService/SummarizeStatements and hands what it keeps to the writer of its kind. */
final class MirrorStatementsId {
    private MirrorStatementsId() {}

    /** What the job keeps of each SummarizeStatements response. */
    record Snapshot(String reportId, String message, String downloadUri, String timezone) {}

    /** Where the job hands each snapshot. */
    interface Writer {
        void send(Snapshot snapshot);
    }

    /** Hands snapshots to acme.sponsorships.v1.SponsorCalculationService. */
    static final class SponsorCalculationWriter implements Writer {
        private final SponsorCalculationServiceGrpc.SponsorCalculationServiceBlockingStub stub;

        SponsorCalculationWriter(ChannelRegistry channels) {
            this.stub = SponsorCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.sponsorships.v1.SponsorCalculationService"));
        }

        @Override
        public void send(Snapshot snapshot) {
            stub.calculateSponsor(CalculateSponsorRequest.newBuilder()
                    .setDetails(CalculateSponsorRequest.Details.newBuilder().setCurrencyCode(snapshot.reportId()))
                    .setReason(snapshot.message())
                    .build());
        }
    }

    /** Passes snapshots to acme.treasury.v1.LiquidityForecastValidationService. */
    static final class LiquidityForecastValidationWriter implements Writer {
        private final LiquidityForecastValidationServiceGrpc.LiquidityForecastValidationServiceBlockingStub stub;

        LiquidityForecastValidationWriter(ChannelRegistry channels) {
            this.stub = LiquidityForecastValidationServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.LiquidityForecastValidationService"));
        }

        @Override
        public void send(Snapshot snapshot) {
            stub.checkLiquidityForecastEligibility(CheckLiquidityForecastEligibilityRequest.newBuilder()
                    .setLiquidityForecast(LiquidityForecast.newBuilder().setNumber(snapshot.downloadUri()))
                    .setReason(snapshot.timezone())
                    .build());
        }
    }

    /** Writes snapshots to acme.lending.v1.CollateralApprovalService. */
    static final class CollateralApprovalWriter implements Writer {
        private final CollateralApprovalServiceGrpc.CollateralApprovalServiceBlockingStub stub;

        CollateralApprovalWriter(ChannelRegistry channels) {
            this.stub = CollateralApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.lending.v1.CollateralApprovalService"));
        }

        @Override
        public void send(Snapshot snapshot) {
            stub.recallCollateral(RecallCollateralRequest.newBuilder().setCollateralId(snapshot.timezone()).build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = StatementQueryServiceGrpc.newBlockingStub(channels.lookup("acme.banking.v1.StatementQueryService"));
        var reply = upstream.summarizeStatements(SummarizeStatementsRequest.newBuilder().setReason("live-mirror-statements-id").build());
        Snapshot snapshot = new Snapshot(
                reply.getReportId(),
                reply.getResult().getMessage(),
                Text.normalize(reply.getDownloadUri()),
                reply.getPeriod().getTimezone());
        Map<String, Supplier<Writer>> factories = Map.of(
                "sponsor-calculation", () -> new SponsorCalculationWriter(channels),
                "liquidity-forecast-validation", () -> new LiquidityForecastValidationWriter(channels),
                "collateral-approval", () -> new CollateralApprovalWriter(channels));
        factories.get("liquidity-forecast-validation").get().send(snapshot);
    }
}
