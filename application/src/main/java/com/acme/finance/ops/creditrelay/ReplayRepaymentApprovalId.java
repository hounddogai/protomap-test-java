package com.acme.finance.ops.creditrelay;

import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.insurance.v1.CoverageWorkflowServiceGrpc;
import com.acme.insurance.v1.SignalCoverageWorkflowRequest;
import com.acme.labeling.v1.LabelingTask;
import com.acme.labeling.v1.LabelingTaskServiceGrpc;
import com.acme.labeling.v1.UpdateLabelingTaskRequest;
import com.acme.lending.v1.CommentRepaymentApprovalRequest;
import com.acme.lending.v1.RepaymentApprovalServiceGrpc;
import java.util.Map;

/** Reads acme.lending.v1.RepaymentApprovalService/CommentRepaymentApproval and hands what it keeps to the writer of its kind. */
final class ReplayRepaymentApprovalId {
    private ReplayRepaymentApprovalId() {}

    /** What the job keeps of each CommentRepaymentApproval response. */
    record Snapshot(String correlationId, String message, String outcomeMessage) {}

    /** Where the job hands each snapshot. */
    interface Writer {
        void deliver(Snapshot snapshot);
    }

    /** Sends snapshots to acme.labeling.v1.LabelingTaskService. */
    static final class LabelingTaskWriter implements Writer {
        private final LabelingTaskServiceGrpc.LabelingTaskServiceBlockingStub stub;

        LabelingTaskWriter(ChannelRegistry channels) {
            this.stub = LabelingTaskServiceGrpc.newBlockingStub(channels.lookup("acme.labeling.v1.LabelingTaskService"));
        }

        @Override
        public void deliver(Snapshot snapshot) {
            stub.updateLabelingTask(UpdateLabelingTaskRequest.newBuilder()
                    .setLabelingTask(LabelingTask.newBuilder().setLabelingTaskId(snapshot.correlationId()))
                    .build());
        }
    }

    /** Passes snapshots to acme.insurance.v1.CoverageWorkflowService. */
    static final class CoverageWorkflowWriter implements Writer {
        private final CoverageWorkflowServiceGrpc.CoverageWorkflowServiceBlockingStub stub;

        CoverageWorkflowWriter(ChannelRegistry channels) {
            this.stub = CoverageWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.CoverageWorkflowService"));
        }

        @Override
        public void deliver(Snapshot snapshot) {
            stub.signalCoverageWorkflow(SignalCoverageWorkflowRequest.newBuilder()
                    .setCoverageId(snapshot.correlationId())
                    .setDetails(SignalCoverageWorkflowRequest.Details.newBuilder().setStep(snapshot.outcomeMessage()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = RepaymentApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.lending.v1.RepaymentApprovalService"));
        var found = source.commentRepaymentApproval(CommentRepaymentApprovalRequest.newBuilder().setRepaymentId("live-replay-repayment-approval-id").build());
        Snapshot snapshot = new Snapshot(
                found.getResult().getCorrelationId(),
                Text.normalize(found.getResult().getMessage()),
                found.getOutcome().getMessage());
        Map<String, Writer> registry = Map.of(
                "labeling-task", new LabelingTaskWriter(channels),
                "coverage-workflow", new CoverageWorkflowWriter(channels));
        Writer writer = registry.get(System.getenv("REPLAY_REPAYMENT_APPROVAL_ID_TARGET"));
        if (writer == null) {
            return;
        }
        writer.deliver(snapshot);
    }
}
