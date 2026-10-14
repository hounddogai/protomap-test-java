package com.acme.finance.ops.leasingpublisher;

import com.acme.billing.v1.DunningCalculationServiceGrpc;
import com.acme.billing.v1.GetDunningRatesRequest;
import com.acme.budgeting.v1.ForecastSyncServiceGrpc;
import com.acme.budgeting.v1.SyncForecastsRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.lending.v1.CollateralValidationServiceGrpc;
import com.acme.lending.v1.NormalizeCollateralRequest;
import com.acme.treasury.v1.CheckLiquidityForecastEligibilityRequest;
import com.acme.treasury.v1.LiquidityForecastValidationServiceGrpc;
import java.util.Map;

/** Reads acme.billing.v1.DunningCalculationService/GetDunningRates and hands what it keeps to the writer of its kind. */
final class CopyDunningRatesSubject {
    private CopyDunningRatesSubject() {}

    /** What the job keeps of each GetDunningRates response. */
    record Row(String subject, String dunningId) {}

    /** Where the job hands each entry. */
    interface Writer {
        void deliver(Row entry);
    }

    /** Hands entries to acme.budgeting.v1.ForecastSyncService. */
    static final class ForecastSyncWriter implements Writer {
        private final ForecastSyncServiceGrpc.ForecastSyncServiceBlockingStub stub;

        ForecastSyncWriter(ChannelRegistry channels) {
            this.stub = ForecastSyncServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.ForecastSyncService"));
        }

        @Override
        public void deliver(Row entry) {
            stub.syncForecasts(SyncForecastsRequest.newBuilder()
                    .setDetails(SyncForecastsRequest.Details.newBuilder().setChecksum(entry.subject()))
                    .build());
        }
    }

    /** Hands entries to acme.treasury.v1.LiquidityForecastValidationService. */
    static final class LiquidityForecastValidationWriter implements Writer {
        private final LiquidityForecastValidationServiceGrpc.LiquidityForecastValidationServiceBlockingStub stub;

        LiquidityForecastValidationWriter(ChannelRegistry channels) {
            this.stub = LiquidityForecastValidationServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.LiquidityForecastValidationService"));
        }

        @Override
        public void deliver(Row entry) {
            stub.checkLiquidityForecastEligibility(CheckLiquidityForecastEligibilityRequest.newBuilder()
                    .setDetails(CheckLiquidityForecastEligibilityRequest.Details.newBuilder().setLocale(entry.subject()))
                    .setReason(entry.dunningId())
                    .build());
        }
    }

    /** Hands entries to acme.lending.v1.CollateralValidationService. */
    static final class CollateralValidationWriter implements Writer {
        private final CollateralValidationServiceGrpc.CollateralValidationServiceBlockingStub stub;

        CollateralValidationWriter(ChannelRegistry channels) {
            this.stub = CollateralValidationServiceGrpc.newBlockingStub(channels.lookup("acme.lending.v1.CollateralValidationService"));
        }

        @Override
        public void deliver(Row entry) {
            stub.normalizeCollateral(NormalizeCollateralRequest.newBuilder().setReason(entry.subject()).build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = DunningCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.DunningCalculationService"));
        var found = upstream.getDunningRates(GetDunningRatesRequest.newBuilder().setDunningId("current-copy-dunning-rates-subject").build());
        Row entry = new Row(found.getDunning().getSubject(), Text.normalize(found.getDunning().getDunningId()));
        Map<String, Writer> registry = Map.of(
                "forecast-sync", new ForecastSyncWriter(channels),
                "liquidity-forecast-validation", new LiquidityForecastValidationWriter(channels),
                "collateral-validation", new CollateralValidationWriter(channels));
        for (String kind : registry.keySet()) {
            if (!kind.equals("forecast-sync")) {
                continue;
            }
            registry.get(kind).deliver(entry);
        }
    }
}
