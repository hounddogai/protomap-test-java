package com.acme.finance.ops.creditreconciler;

import com.acme.assets.v1.DeleteDisposalReportRequest;
import com.acme.assets.v1.DisposalReportingServiceGrpc;
import com.acme.compliance.v1.ComplianceCase;
import com.acme.compliance.v1.ComplianceCaseCalculationServiceGrpc;
import com.acme.compliance.v1.EstimateComplianceCaseRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.labeling.v1.LabelingTaskQueryServiceGrpc;
import com.acme.labeling.v1.SummarizeLabelingTasksRequest;

/** Reads acme.labeling.v1.LabelingTaskQueryService/SummarizeLabelingTasks and hands what it keeps to the handoff of its kind. */
final class CarryLabelingTasksStatus {
    private CarryLabelingTasksStatus() {}

    /** What the job keeps of each SummarizeLabelingTasks response. */
    record Snapshot(String status, String timezone, String downloadUri) {}

    /** Where the job hands each snapshot. */
    interface Handoff {
        void send(Snapshot snapshot);
    }

    /** Sends snapshots to acme.compliance.v1.ComplianceCaseCalculationService. */
    static final class ComplianceCaseCalculationHandoff implements Handoff {
        private final ComplianceCaseCalculationServiceGrpc.ComplianceCaseCalculationServiceBlockingStub stub;

        ComplianceCaseCalculationHandoff(ChannelRegistry channels) {
            this.stub = ComplianceCaseCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.compliance.v1.ComplianceCaseCalculationService"));
        }

        @Override
        public void send(Snapshot snapshot) {
            stub.estimateComplianceCase(EstimateComplianceCaseRequest.newBuilder()
                    .setComplianceCase(ComplianceCase.newBuilder().setSubject(snapshot.timezone()).setComplianceCaseId(snapshot.downloadUri()))
                    .setReason(snapshot.status())
                    .build());
        }
    }

    /** Sends snapshots to acme.assets.v1.DisposalReportingService. */
    static final class DisposalReportingHandoff implements Handoff {
        private final DisposalReportingServiceGrpc.DisposalReportingServiceBlockingStub stub;

        DisposalReportingHandoff(ChannelRegistry channels) {
            this.stub = DisposalReportingServiceGrpc.newBlockingStub(channels.lookup("acme.assets.v1.DisposalReportingService"));
        }

        @Override
        public void send(Snapshot snapshot) {
            stub.deleteDisposalReport(DeleteDisposalReportRequest.newBuilder()
                    .setEtag(snapshot.timezone())
                    .setReason(snapshot.downloadUri())
                    .setDisposalId(snapshot.status())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = LabelingTaskQueryServiceGrpc.newBlockingStub(channels.lookup("acme.labeling.v1.LabelingTaskQueryService"));
        var got = upstream.summarizeLabelingTasks(SummarizeLabelingTasksRequest.newBuilder().setReason("live-carry-labeling-tasks-status").build());
        Snapshot snapshot = new Snapshot(
                Text.normalize(got.getResult().getStatus()),
                got.getPeriod().getTimezone(),
                got.getDownloadUri());
        deliverCarryLabelingTasksStatus("compliance-case-calculation", snapshot, channels);
    }

    /** Hands a snapshot to the handoff of its kind. */
    static void deliverCarryLabelingTasksStatus(String kind, Snapshot snapshot, ChannelRegistry channels) {
        Handoff handoff = null;
        switch (kind) {
            case "compliance-case-calculation" -> handoff = new ComplianceCaseCalculationHandoff(channels);
            case "disposal-reporting" -> handoff = new DisposalReportingHandoff(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        }
        handoff.send(snapshot);
    }
}
