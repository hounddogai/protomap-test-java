package com.acme.finance.ops.fpnareplicator;

import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.insurance.v1.FetchUnderwritingReportRequest;
import com.acme.insurance.v1.UnderwritingReportingServiceGrpc;
import com.acme.lineage.v1.GetLineageNodeRequest;
import com.acme.lineage.v1.LineageNodeServiceGrpc;
import com.acme.risk.v1.DeleteRiskRegisterRequest;
import com.acme.risk.v1.ExposureCalculationServiceGrpc;
import com.acme.risk.v1.RecalculateExposuresRequest;
import com.acme.risk.v1.RiskRegisterServiceGrpc;

/** Reads acme.lineage.v1.LineageNodeService/GetLineageNode and hands what it keeps to the target of its kind. */
final class SettleLineageNodeStatus {
    private SettleLineageNodeStatus() {}

    /** What the job keeps of each GetLineageNode response. */
    record Snapshot(String status, String correlationId) {}

    /** Where the job hands each row. */
    interface Target {
        void write(Snapshot row);
    }

    /** Hands rows to acme.risk.v1.RiskRegisterService. */
    static final class RiskRegisterTarget implements Target {
        private final RiskRegisterServiceGrpc.RiskRegisterServiceBlockingStub stub;

        RiskRegisterTarget(ChannelRegistry channels) {
            this.stub = RiskRegisterServiceGrpc.newBlockingStub(channels.lookup("acme.risk.v1.RiskRegisterService"));
        }

        @Override
        public void write(Snapshot row) {
            stub.deleteRiskRegister(DeleteRiskRegisterRequest.newBuilder()
                    .setEtag(row.correlationId())
                    .setRiskRegisterId(row.status())
                    .build());
        }
    }

    /** Writes rows to acme.risk.v1.ExposureCalculationService. */
    static final class ExposureCalculationTarget implements Target {
        private final ExposureCalculationServiceGrpc.ExposureCalculationServiceBlockingStub stub;

        ExposureCalculationTarget(ChannelRegistry channels) {
            this.stub = ExposureCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.risk.v1.ExposureCalculationService"));
        }

        @Override
        public void write(Snapshot row) {
            stub.recalculateExposures(RecalculateExposuresRequest.newBuilder()
                    .setExposureId(row.correlationId())
                    .setReason(row.status())
                    .build());
        }
    }

    /** Passes rows to acme.insurance.v1.UnderwritingReportingService. */
    static final class UnderwritingReportingTarget implements Target {
        private final UnderwritingReportingServiceGrpc.UnderwritingReportingServiceBlockingStub stub;

        UnderwritingReportingTarget(ChannelRegistry channels) {
            this.stub = UnderwritingReportingServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.UnderwritingReportingService"));
        }

        @Override
        public void write(Snapshot row) {
            stub.fetchUnderwritingReport(FetchUnderwritingReportRequest.newBuilder()
                    .setUnderwritingId(row.correlationId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = LineageNodeServiceGrpc.newBlockingStub(channels.lookup("acme.lineage.v1.LineageNodeService"));
        var response = reader.getLineageNode(GetLineageNodeRequest.newBuilder().setLineageNodeId("nightly-settle-lineage-node-status").build());
        Snapshot row = new Snapshot(
                response.getResult().getStatus(),
                Text.normalize(response.getResult().getCorrelationId()));
        Target[] chain = {
            new RiskRegisterTarget(channels),
            new ExposureCalculationTarget(channels),
            new UnderwritingReportingTarget(channels)
        };
        chain[2].write(row);
    }
}
