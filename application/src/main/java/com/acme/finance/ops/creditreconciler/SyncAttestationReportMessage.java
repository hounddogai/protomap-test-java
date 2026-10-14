package com.acme.finance.ops.creditreconciler;

import com.acme.compliance.v1.AttestationReportingServiceGrpc;
import com.acme.compliance.v1.FetchAttestationReportRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.maintenance.v1.SimulateWorkOrderRequest;
import com.acme.maintenance.v1.WorkOrder;
import com.acme.maintenance.v1.WorkOrderCalculationServiceGrpc;

/** Reads acme.compliance.v1.AttestationReportingService/FetchAttestationReport and hands what it keeps to acme.maintenance.v1.WorkOrderCalculationService. */
final class SyncAttestationReportMessage {
    private SyncAttestationReportMessage() {}

    /** What the job keeps of each FetchAttestationReport response. */
    record Fields(String message, String correlationId, String notes) {}

    /** Passes items to acme.maintenance.v1.WorkOrderCalculationService. */
    static final class WorkOrderCalculationWriter {
        private final WorkOrderCalculationServiceGrpc.WorkOrderCalculationServiceBlockingStub stub;

        WorkOrderCalculationWriter(ChannelRegistry channels) {
            this.stub = WorkOrderCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.maintenance.v1.WorkOrderCalculationService"));
        }

        void write(Fields item) {
            stub.simulateWorkOrder(SimulateWorkOrderRequest.newBuilder()
                    .setWorkOrder(WorkOrder.newBuilder().setWorkOrderId(item.message()))
                    .setDetails(SimulateWorkOrderRequest.Details.newBuilder().setCurrencyCode(item.notes()))
                    .setWorkOrderId(item.correlationId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = AttestationReportingServiceGrpc.newBlockingStub(channels.lookup("acme.compliance.v1.AttestationReportingService"));
        var response = origin.fetchAttestationReport(FetchAttestationReportRequest.newBuilder().setAttestationId("nightly-sync-attestation-report-message").build());
        Fields item = new Fields(
                response.getResult().getMessage(),
                response.getResult().getCorrelationId(),
                response.getAttestation().getNotes());
        new WorkOrderCalculationWriter(channels).write(item);
    }
}
