package com.acme.finance.ops.cashmgmtbackfill;

import com.acme.billing.v1.BillingAccountValidationServiceGrpc;
import com.acme.billing.v1.PreviewBillingAccountRequest;
import com.acme.budgeting.v1.EstimateForecastRequest;
import com.acme.budgeting.v1.ForecastCalculationServiceGrpc;
import com.acme.featureflags.v1.CloneFeatureFlagRequest;
import com.acme.featureflags.v1.FeatureFlag;
import com.acme.featureflags.v1.FeatureFlagServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import java.util.Map;

/** Reads acme.budgeting.v1.ForecastCalculationService/EstimateForecast and hands what it keeps to the sink of its kind. */
final class CarryForecastCode {
    private CarryForecastCode() {}

    /** What the job keeps of each EstimateForecast response. */
    record Fields(String currencyCode, String notes, String number) {}

    /** Where the job hands each snapshot. */
    interface Sink {
        void write(Fields snapshot);
    }

    /** Hands snapshots to acme.featureflags.v1.FeatureFlagService. */
    static final class FeatureFlagSink implements Sink {
        private final FeatureFlagServiceGrpc.FeatureFlagServiceBlockingStub stub;

        FeatureFlagSink(ChannelRegistry channels) {
            this.stub = FeatureFlagServiceGrpc.newBlockingStub(channels.lookup("acme.featureflags.v1.FeatureFlagService"));
        }

        @Override
        public void write(Fields snapshot) {
            stub.cloneFeatureFlag(CloneFeatureFlagRequest.newBuilder()
                    .setFeatureFlag(FeatureFlag.newBuilder().setName(snapshot.currencyCode()))
                    .setRequestId(snapshot.number())
                    .build());
        }
    }

    /** Hands snapshots to acme.billing.v1.BillingAccountValidationService. */
    static final class BillingAccountValidationSink implements Sink {
        private final BillingAccountValidationServiceGrpc.BillingAccountValidationServiceBlockingStub stub;

        BillingAccountValidationSink(ChannelRegistry channels) {
            this.stub = BillingAccountValidationServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.BillingAccountValidationService"));
        }

        @Override
        public void write(Fields snapshot) {
            stub.previewBillingAccount(PreviewBillingAccountRequest.newBuilder().setReason(snapshot.notes()).build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = ForecastCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.ForecastCalculationService"));
        var response = source.estimateForecast(EstimateForecastRequest.newBuilder().setReason("main-carry-forecast-code").build());
        Fields snapshot = new Fields(
                Text.normalize(response.getBreakdown().getCurrencyCode()),
                response.getForecast().getNotes(),
                response.getForecast().getNumber());
        Map<String, Sink> registry = Map.of(
                "feature-flag", new FeatureFlagSink(channels),
                "billing-account-validation", new BillingAccountValidationSink(channels));
        registry.get("billing-account-validation").write(snapshot);
    }
}
