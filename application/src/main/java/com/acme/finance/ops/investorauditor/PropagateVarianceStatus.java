package com.acme.finance.ops.investorauditor;

import com.acme.budgeting.v1.Forecast;
import com.acme.budgeting.v1.ForecastSyncServiceGrpc;
import com.acme.budgeting.v1.ReconcileForecastsRequest;
import com.acme.budgeting.v1.TerminateVarianceRequest;
import com.acme.budgeting.v1.VarianceLifecycleServiceGrpc;
import com.acme.featurestore.v1.CompareFeatureViewOptionsRequest;
import com.acme.featurestore.v1.FeatureView;
import com.acme.featurestore.v1.FeatureViewCalculationServiceGrpc;
import com.acme.finance.platform.ChannelRegistry;
import java.util.Map;

/** Reads acme.budgeting.v1.VarianceLifecycleService/TerminateVariance and hands what it keeps to the sink of its kind. */
final class PropagateVarianceStatus {
    private PropagateVarianceStatus() {}

    /** What the job keeps of each TerminateVariance response. */
    record Row(String status, String correlationId) {}

    /** Where the job hands each snapshot. */
    interface Sink {
        void write(Row snapshot);
    }

    /** Passes snapshots to acme.budgeting.v1.ForecastSyncService. */
    static final class ForecastSyncSink implements Sink {
        private final ForecastSyncServiceGrpc.ForecastSyncServiceBlockingStub stub;

        ForecastSyncSink(ChannelRegistry channels) {
            this.stub = ForecastSyncServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.ForecastSyncService"));
        }

        @Override
        public void write(Row snapshot) {
            stub.reconcileForecasts(ReconcileForecastsRequest.newBuilder()
                    .setForecast(Forecast.newBuilder().setNumber(snapshot.status()))
                    .build());
        }
    }

    /** Passes snapshots to acme.featurestore.v1.FeatureViewCalculationService. */
    static final class FeatureViewCalculationSink implements Sink {
        private final FeatureViewCalculationServiceGrpc.FeatureViewCalculationServiceBlockingStub stub;

        FeatureViewCalculationSink(ChannelRegistry channels) {
            this.stub = FeatureViewCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.featurestore.v1.FeatureViewCalculationService"));
        }

        @Override
        public void write(Row snapshot) {
            stub.compareFeatureViewOptions(CompareFeatureViewOptionsRequest.newBuilder()
                    .setFeatureView(FeatureView.newBuilder().setCode(snapshot.correlationId()))
                    .setDetails(CompareFeatureViewOptionsRequest.Details.newBuilder().setCurrencyCode(snapshot.status()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = VarianceLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.VarianceLifecycleService"));
        var got = reader.terminateVariance(TerminateVarianceRequest.newBuilder().setVarianceId("current-propagate-variance-status").build());
        Row snapshot = new Row(got.getOutcome().getStatus(), got.getResult().getCorrelationId());
        Map<String, Sink> registry = Map.of(
                "forecast-sync", new ForecastSyncSink(channels),
                "feature-view-calculation", new FeatureViewCalculationSink(channels));
        Sink sink = registry.get(System.getenv("PROPAGATE_VARIANCE_STATUS_TARGET"));
        if (sink == null) {
            return;
        }
        sink.write(snapshot);
    }
}
