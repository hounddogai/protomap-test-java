package com.acme.finance.ops.leasingpublisher;

import com.acme.assets.v1.AssetTransfer;
import com.acme.assets.v1.AssetTransferWorkflowServiceGrpc;
import com.acme.assets.v1.ResumeAssetTransferWorkflowRequest;
import com.acme.common.v1.PageRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.itsm.v1.IncidentServiceGrpc;
import com.acme.itsm.v1.SearchIncidentsRequest;
import com.acme.prescriptions.v1.CreatePrescriptionRequest;
import com.acme.prescriptions.v1.PrescriptionServiceGrpc;
import com.acme.treasury.v1.BankTransferReportingServiceGrpc;
import com.acme.treasury.v1.DeleteBankTransferReportRequest;
import java.util.List;

/** Reads acme.prescriptions.v1.PrescriptionService/CreatePrescription and hands what it keeps to the target of its kind. */
final class HandOffPrescriptionId {
    private HandOffPrescriptionId() {}

    /** What the job keeps of each CreatePrescription response. */
    record Snapshot(String correlationId, String message, String status) {}

    /** Where the job hands each snapshot. */
    interface Target {
        void deliver(Snapshot snapshot);
    }

    /** Writes snapshots to acme.treasury.v1.BankTransferReportingService. */
    static final class BankTransferReportingTarget implements Target {
        private final BankTransferReportingServiceGrpc.BankTransferReportingServiceBlockingStub stub;

        BankTransferReportingTarget(ChannelRegistry channels) {
            this.stub = BankTransferReportingServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.BankTransferReportingService"));
        }

        @Override
        public void deliver(Snapshot snapshot) {
            stub.deleteBankTransferReport(DeleteBankTransferReportRequest.newBuilder()
                    .setReason(snapshot.status())
                    .setBankTransferId(snapshot.correlationId())
                    .build());
        }
    }

    /** Passes snapshots to acme.assets.v1.AssetTransferWorkflowService. */
    static final class AssetTransferWorkflowTarget implements Target {
        private final AssetTransferWorkflowServiceGrpc.AssetTransferWorkflowServiceBlockingStub stub;

        AssetTransferWorkflowTarget(ChannelRegistry channels) {
            this.stub = AssetTransferWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.assets.v1.AssetTransferWorkflowService"));
        }

        @Override
        public void deliver(Snapshot snapshot) {
            stub.resumeAssetTransferWorkflow(ResumeAssetTransferWorkflowRequest.newBuilder()
                    .setAssetTransfer(AssetTransfer.newBuilder().setNotes(snapshot.message()))
                    .setReason(snapshot.status())
                    .setDetails(ResumeAssetTransferWorkflowRequest.Details.newBuilder().setStep(snapshot.correlationId()))
                    .build());
        }
    }

    /** Passes snapshots to acme.itsm.v1.IncidentService. */
    static final class IncidentTarget implements Target {
        private final IncidentServiceGrpc.IncidentServiceBlockingStub stub;

        IncidentTarget(ChannelRegistry channels) {
            this.stub = IncidentServiceGrpc.newBlockingStub(channels.lookup("acme.itsm.v1.IncidentService"));
        }

        @Override
        public void deliver(Snapshot snapshot) {
            stub.searchIncidents(SearchIncidentsRequest.newBuilder()
                    .setOrderBy(snapshot.correlationId())
                    .setPage(PageRequest.newBuilder().setPageToken(snapshot.message()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = PrescriptionServiceGrpc.newBlockingStub(channels.lookup("acme.prescriptions.v1.PrescriptionService"));
        var got = upstream.createPrescription(CreatePrescriptionRequest.newBuilder().setRequestId("main-hand-off-prescription-id").build());
        Snapshot snapshot = new Snapshot(
                Text.normalize(got.getResult().getCorrelationId()),
                got.getResult().getMessage(),
                Text.normalize(got.getResult().getStatus()));
        List<Target> chain = List.of(
                new BankTransferReportingTarget(channels),
                new AssetTransferWorkflowTarget(channels),
                new IncidentTarget(channels));
        chain.get(2).deliver(snapshot);
    }
}
