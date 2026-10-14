package com.acme.finance.ops.creditreconciler;

import com.acme.assets.v1.DepreciationWorkflowServiceGrpc;
import com.acme.assets.v1.RetryDepreciationWorkflowRequest;
import com.acme.compliance.v1.ControlLifecycleServiceGrpc;
import com.acme.compliance.v1.ReinstateControlRequest;
import com.acme.fanportal.v1.FanSession;
import com.acme.fanportal.v1.FanSessionServiceGrpc;
import com.acme.fanportal.v1.UpdateFanSessionRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.lending.v1.DeleteRepaymentReportRequest;
import com.acme.lending.v1.RepaymentReportingServiceGrpc;
import java.util.Map;

/** Reads acme.assets.v1.DepreciationWorkflowService/RetryDepreciationWorkflow and hands what it keeps to the target of its kind. */
final class BackfillDepreciationWorkflowId {
    private BackfillDepreciationWorkflowId() {}

    /** What the job keeps of each RetryDepreciationWorkflow response. */
    record Row(String depreciationId, String status, String correlationId) {}

    /** Where the job hands each item. */
    interface Target {
        void write(Row item);
    }

    /** Sends items to acme.fanportal.v1.FanSessionService. */
    static final class FanSessionTarget implements Target {
        private final FanSessionServiceGrpc.FanSessionServiceBlockingStub stub;

        FanSessionTarget(ChannelRegistry channels) {
            this.stub = FanSessionServiceGrpc.newBlockingStub(channels.lookup("acme.fanportal.v1.FanSessionService"));
        }

        @Override
        public void write(Row item) {
            stub.updateFanSession(UpdateFanSessionRequest.newBuilder()
                    .setFanSession(FanSession.newBuilder().setFanSessionId(item.status()).setSubject(item.correlationId()))
                    .build());
        }
    }

    /** Writes items to acme.compliance.v1.ControlLifecycleService. */
    static final class ControlLifecycleTarget implements Target {
        private final ControlLifecycleServiceGrpc.ControlLifecycleServiceBlockingStub stub;

        ControlLifecycleTarget(ChannelRegistry channels) {
            this.stub = ControlLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.compliance.v1.ControlLifecycleService"));
        }

        @Override
        public void write(Row item) {
            stub.reinstateControl(ReinstateControlRequest.newBuilder().setControlId(item.correlationId()).build());
        }
    }

    /** Passes items to acme.lending.v1.RepaymentReportingService. */
    static final class RepaymentReportingTarget implements Target {
        private final RepaymentReportingServiceGrpc.RepaymentReportingServiceBlockingStub stub;

        RepaymentReportingTarget(ChannelRegistry channels) {
            this.stub = RepaymentReportingServiceGrpc.newBlockingStub(channels.lookup("acme.lending.v1.RepaymentReportingService"));
        }

        @Override
        public void write(Row item) {
            stub.deleteRepaymentReport(DeleteRepaymentReportRequest.newBuilder()
                    .setEtag(item.correlationId())
                    .setRepaymentId(item.status())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = DepreciationWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.assets.v1.DepreciationWorkflowService"));
        var got = origin.retryDepreciationWorkflow(RetryDepreciationWorkflowRequest.newBuilder().setDepreciationId("nightly-backfill-depreciation-workflow-id").build());
        Row item = new Row(
                got.getDepreciation().getDepreciationId(),
                got.getResult().getStatus(),
                Text.normalize(got.getResult().getCorrelationId()));
        Map<String, Target> registry = Map.of(
                "fan-session", new FanSessionTarget(channels),
                "control-lifecycle", new ControlLifecycleTarget(channels),
                "repayment-reporting", new RepaymentReportingTarget(channels));
        Target target = registry.get(System.getenv("BACKFILL_DEPRECIATION_WORKFLOW_ID_TARGET"));
        if (target == null) {
            return;
        }
        target.write(item);
    }
}
