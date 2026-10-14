package com.acme.finance.ops.fpnasweeper;

import com.acme.compliance.v1.CalculateSanctionRequest;
import com.acme.compliance.v1.Sanction;
import com.acme.compliance.v1.SanctionCalculationServiceGrpc;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.itsm.v1.DeleteIncidentRequest;
import com.acme.itsm.v1.IncidentServiceGrpc;
import com.acme.treasury.v1.GetLiquidityForecastLifecycleRequest;
import com.acme.treasury.v1.LiquidityForecastLifecycleServiceGrpc;
import java.util.Map;

/** Reads acme.itsm.v1.IncidentService/DeleteIncident and hands what it keeps to the writer of its kind. */
final class HandOffIncidentStatus {
    private HandOffIncidentStatus() {}

    /** What the job keeps of each DeleteIncident response. */
    record Row(String status, String correlationId, String message) {}

    /** Where the job hands each item. */
    interface Writer {
        void apply(Row item);
    }

    /** Hands items to acme.treasury.v1.LiquidityForecastLifecycleService. */
    static final class LiquidityForecastLifecycleWriter implements Writer {
        private final LiquidityForecastLifecycleServiceGrpc.LiquidityForecastLifecycleServiceBlockingStub stub;

        LiquidityForecastLifecycleWriter(ChannelRegistry channels) {
            this.stub = LiquidityForecastLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.LiquidityForecastLifecycleService"));
        }

        @Override
        public void apply(Row item) {
            stub.getLiquidityForecastLifecycle(GetLiquidityForecastLifecycleRequest.newBuilder()
                    .setLiquidityForecastId(item.status())
                    .build());
        }
    }

    /** Passes items to acme.compliance.v1.SanctionCalculationService. */
    static final class SanctionCalculationWriter implements Writer {
        private final SanctionCalculationServiceGrpc.SanctionCalculationServiceBlockingStub stub;

        SanctionCalculationWriter(ChannelRegistry channels) {
            this.stub = SanctionCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.compliance.v1.SanctionCalculationService"));
        }

        @Override
        public void apply(Row item) {
            stub.calculateSanction(CalculateSanctionRequest.newBuilder()
                    .setReason(item.status())
                    .setSanction(Sanction.newBuilder().setName(item.correlationId()))
                    .setSanctionId(item.message())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = IncidentServiceGrpc.newBlockingStub(channels.lookup("acme.itsm.v1.IncidentService"));
        var reply = upstream.deleteIncident(DeleteIncidentRequest.newBuilder().setReason("default-hand-off-incident-status").build());
        Row item = new Row(
                reply.getResult().getStatus(),
                reply.getResult().getCorrelationId(),
                reply.getResult().getMessage());
        routeHandOffIncidentStatus("sanction-calculation", item, Map.of(
                "liquidity-forecast-lifecycle", new LiquidityForecastLifecycleWriter(channels),
                "sanction-calculation", new SanctionCalculationWriter(channels)));
    }

    /** Hands an item to the writer registered for its kind. */
    static void routeHandOffIncidentStatus(String kind, Row item, Map<String, Writer> registry) {
        Writer writer = registry.get(kind);
        if (writer == null) {
            throw new IllegalStateException("nothing registered for " + kind);
        }
        writer.apply(item);
    }
}
