package com.acme.finance.ops.investorauditor;

import com.acme.datahub.v1.CloneWorkspaceRequest;
import com.acme.datahub.v1.WorkspaceServiceGrpc;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.risk.v1.ExposureWorkflowServiceGrpc;
import com.acme.risk.v1.ResumeExposureWorkflowRequest;
import com.acme.treasury.v1.CashPositionServiceGrpc;
import com.acme.treasury.v1.GetCashPositionRequest;
import java.util.Map;

/** Reads acme.risk.v1.ExposureWorkflowService/ResumeExposureWorkflow and hands what it keeps to the target of its kind. */
final class CopyExposureWorkflowCode {
    private CopyExposureWorkflowCode() {}

    /** What the job keeps of each ResumeExposureWorkflow response. */
    record Extract(String currencyCode, String correlationId) {}

    /** Where the job hands each snapshot. */
    interface Target {
        void write(Extract snapshot);
    }

    /** Hands snapshots to acme.treasury.v1.CashPositionService. */
    static final class CashPositionTarget implements Target {
        private final CashPositionServiceGrpc.CashPositionServiceBlockingStub stub;

        CashPositionTarget(ChannelRegistry channels) {
            this.stub = CashPositionServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.CashPositionService"));
        }

        @Override
        public void write(Extract snapshot) {
            stub.getCashPosition(GetCashPositionRequest.newBuilder()
                    .setCashPositionId(snapshot.correlationId())
                    .build());
        }
    }

    /** Writes snapshots to acme.datahub.v1.WorkspaceService. */
    static final class WorkspaceTarget implements Target {
        private final WorkspaceServiceGrpc.WorkspaceServiceBlockingStub stub;

        WorkspaceTarget(ChannelRegistry channels) {
            this.stub = WorkspaceServiceGrpc.newBlockingStub(channels.lookup("acme.datahub.v1.WorkspaceService"));
        }

        @Override
        public void write(Extract snapshot) {
            stub.cloneWorkspace(CloneWorkspaceRequest.newBuilder().setRequestId(snapshot.currencyCode()).build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = ExposureWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.risk.v1.ExposureWorkflowService"));
        var got = reader.resumeExposureWorkflow(ResumeExposureWorkflowRequest.newBuilder().setExposureId("current-copy-exposure-workflow-code").build());
        Extract snapshot = new Extract(got.getExposure().getCurrencyCode(), got.getResult().getCorrelationId());
        routeCopyExposureWorkflowCode("workspace", snapshot, Map.of(
                "cash-position", new CashPositionTarget(channels),
                "workspace", new WorkspaceTarget(channels)));
    }

    /** Hands a snapshot to the target registered for its kind. */
    static void routeCopyExposureWorkflowCode(String kind, Extract snapshot, Map<String, Target> registry) {
        Target target = registry.get(kind);
        if (target == null) {
            throw new IllegalStateException("nothing registered for " + kind);
        }
        target.write(snapshot);
    }
}
