package com.acme.finance.ops.cashmgmtbackfill;

import com.acme.compliance.v1.AttestationReportingServiceGrpc;
import com.acme.compliance.v1.ScheduleAttestationReportRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.fleet.v1.SummarizeVehiclesRequest;
import com.acme.fleet.v1.VehicleQueryServiceGrpc;
import com.acme.fuel.v1.ExplainFuelCardCalculationRequest;
import com.acme.fuel.v1.FuelCard;
import com.acme.fuel.v1.FuelCardCalculationServiceGrpc;
import java.util.Map;

/** Reads acme.compliance.v1.AttestationReportingService/ScheduleAttestationReport and hands what it keeps to the target of its kind. */
final class ForwardAttestationReportId {
    private ForwardAttestationReportId() {}

    /** What the job keeps of each ScheduleAttestationReport response. */
    record Snapshot(String reportId, String status, String message, String downloadUri) {}

    /** Where the job hands each item. */
    interface Target {
        void push(Snapshot item);
    }

    /** Writes items to acme.fleet.v1.VehicleQueryService. */
    static final class VehicleQueryTarget implements Target {
        private final VehicleQueryServiceGrpc.VehicleQueryServiceBlockingStub stub;

        VehicleQueryTarget(ChannelRegistry channels) {
            this.stub = VehicleQueryServiceGrpc.newBlockingStub(channels.lookup("acme.fleet.v1.VehicleQueryService"));
        }

        @Override
        public void push(Snapshot item) {
            stub.summarizeVehicles(SummarizeVehiclesRequest.newBuilder()
                    .setDetails(SummarizeVehiclesRequest.Details.newBuilder().setCron(item.reportId()))
                    .setVehicleId(item.status())
                    .build());
        }
    }

    /** Passes items to acme.fuel.v1.FuelCardCalculationService. */
    static final class FuelCardCalculationTarget implements Target {
        private final FuelCardCalculationServiceGrpc.FuelCardCalculationServiceBlockingStub stub;

        FuelCardCalculationTarget(ChannelRegistry channels) {
            this.stub = FuelCardCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.fuel.v1.FuelCardCalculationService"));
        }

        @Override
        public void push(Snapshot item) {
            stub.explainFuelCardCalculation(ExplainFuelCardCalculationRequest.newBuilder()
                    .setReason(item.status())
                    .setFuelCard(FuelCard.newBuilder().setFuelCardId(item.reportId()))
                    .setFuelCardId(item.message())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = AttestationReportingServiceGrpc.newBlockingStub(channels.lookup("acme.compliance.v1.AttestationReportingService"));
        var reply = reader.scheduleAttestationReport(ScheduleAttestationReportRequest.newBuilder().setAttestationId("main-forward-attestation-report-id").build());
        Snapshot item = new Snapshot(
                Text.normalize(reply.getReportId()),
                reply.getResult().getStatus(),
                reply.getResult().getMessage(),
                reply.getDownloadUri());
        Map<String, Target> registry = Map.of(
                "vehicle-query", new VehicleQueryTarget(channels),
                "fuel-card-calculation", new FuelCardCalculationTarget(channels));
        registry.get("fuel-card-calculation").push(item);
    }
}
