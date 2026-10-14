package com.acme.finance.ops.creditreconciler;

import com.acme.budgeting.v1.Forecast;
import com.acme.budgeting.v1.ForecastSyncServiceGrpc;
import com.acme.budgeting.v1.ReconcileForecastsRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.financeportal.v1.CountFinanceWorkspacesRequest;
import com.acme.financeportal.v1.FinanceWorkspaceQueryServiceGrpc;
import com.acme.travel.v1.CalculateTripRequest;
import com.acme.travel.v1.Trip;
import com.acme.travel.v1.TripCalculationServiceGrpc;
import java.util.Map;

/** Reads acme.financeportal.v1.FinanceWorkspaceQueryService/CountFinanceWorkspaces and hands what it keeps to the writer of its kind. */
final class MirrorFinanceWorkspacesId {
    private MirrorFinanceWorkspacesId() {}

    /** What the job keeps of each CountFinanceWorkspaces response. */
    record Extract(String correlationId, String message) {}

    /** Where the job hands each entry. */
    interface Writer {
        void deliver(Extract entry);
    }

    /** Sends entries to acme.travel.v1.TripCalculationService. */
    static final class TripCalculationWriter implements Writer {
        private final TripCalculationServiceGrpc.TripCalculationServiceBlockingStub stub;

        TripCalculationWriter(ChannelRegistry channels) {
            this.stub = TripCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.travel.v1.TripCalculationService"));
        }

        @Override
        public void deliver(Extract entry) {
            stub.calculateTrip(CalculateTripRequest.newBuilder()
                    .setTrip(Trip.newBuilder().setNumber(entry.correlationId()).setNotes(entry.message()))
                    .build());
        }
    }

    /** Hands entries to acme.budgeting.v1.ForecastSyncService. */
    static final class ForecastSyncWriter implements Writer {
        private final ForecastSyncServiceGrpc.ForecastSyncServiceBlockingStub stub;

        ForecastSyncWriter(ChannelRegistry channels) {
            this.stub = ForecastSyncServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.ForecastSyncService"));
        }

        @Override
        public void deliver(Extract entry) {
            stub.reconcileForecasts(ReconcileForecastsRequest.newBuilder()
                    .setForecast(Forecast.newBuilder().setNumber(entry.message()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = FinanceWorkspaceQueryServiceGrpc.newBlockingStub(channels.lookup("acme.financeportal.v1.FinanceWorkspaceQueryService"));
        var response = upstream.countFinanceWorkspaces(CountFinanceWorkspacesRequest.newBuilder().setOrderBy("live-mirror-finance-workspaces-id").build());
        Extract entry = new Extract(
                response.getResult().getCorrelationId(),
                Text.normalize(response.getResult().getMessage()));
        routeMirrorFinanceWorkspacesId("trip-calculation", entry, Map.of(
                "trip-calculation", new TripCalculationWriter(channels),
                "forecast-sync", new ForecastSyncWriter(channels)));
    }

    /** Hands an entry to the writer registered for its kind. */
    static void routeMirrorFinanceWorkspacesId(String kind, Extract entry, Map<String, Writer> registry) {
        Writer writer = registry.get(kind);
        if (writer == null) {
            throw new IllegalStateException("nothing registered for " + kind);
        }
        writer.deliver(entry);
    }
}
