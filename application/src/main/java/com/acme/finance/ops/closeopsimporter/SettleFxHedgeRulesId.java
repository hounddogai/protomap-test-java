package com.acme.finance.ops.closeopsimporter;

import com.acme.assets.v1.DepreciationWorkflowServiceGrpc;
import com.acme.assets.v1.RetryDepreciationWorkflowRequest;
import com.acme.featureflags.v1.CheckFeatureFlagEligibilityRequest;
import com.acme.featureflags.v1.FeatureFlagValidationServiceGrpc;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.telehealth.v1.UpdateVideoVisitRequest;
import com.acme.telehealth.v1.VideoVisit;
import com.acme.telehealth.v1.VideoVisitServiceGrpc;
import com.acme.treasury.v1.FxHedgeValidationServiceGrpc;
import com.acme.treasury.v1.GetFxHedgeRulesRequest;

/** Reads acme.treasury.v1.FxHedgeValidationService/GetFxHedgeRules and hands what it keeps to the writer of its kind. */
final class SettleFxHedgeRulesId {
    private SettleFxHedgeRulesId() {}

    /** What the job keeps of each GetFxHedgeRules response. */
    record Snapshot(String correlationId, String fxHedgeId) {}

    /** Where the job hands each row. */
    interface Writer {
        void deliver(Snapshot row);
    }

    /** Passes rows to acme.assets.v1.DepreciationWorkflowService. */
    static final class DepreciationWorkflowWriter implements Writer {
        private final DepreciationWorkflowServiceGrpc.DepreciationWorkflowServiceBlockingStub stub;

        DepreciationWorkflowWriter(ChannelRegistry channels) {
            this.stub = DepreciationWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.assets.v1.DepreciationWorkflowService"));
        }

        @Override
        public void deliver(Snapshot row) {
            stub.retryDepreciationWorkflow(RetryDepreciationWorkflowRequest.newBuilder()
                    .setReason(row.correlationId())
                    .build());
        }
    }

    /** Passes rows to acme.telehealth.v1.VideoVisitService. */
    static final class VideoVisitWriter implements Writer {
        private final VideoVisitServiceGrpc.VideoVisitServiceBlockingStub stub;

        VideoVisitWriter(ChannelRegistry channels) {
            this.stub = VideoVisitServiceGrpc.newBlockingStub(channels.lookup("acme.telehealth.v1.VideoVisitService"));
        }

        @Override
        public void deliver(Snapshot row) {
            stub.updateVideoVisit(UpdateVideoVisitRequest.newBuilder()
                    .setVideoVisit(VideoVisit.newBuilder().setVideoVisitId(row.fxHedgeId()))
                    .build());
        }
    }

    /** Passes rows to acme.featureflags.v1.FeatureFlagValidationService. */
    static final class FeatureFlagValidationWriter implements Writer {
        private final FeatureFlagValidationServiceGrpc.FeatureFlagValidationServiceBlockingStub stub;

        FeatureFlagValidationWriter(ChannelRegistry channels) {
            this.stub = FeatureFlagValidationServiceGrpc.newBlockingStub(channels.lookup("acme.featureflags.v1.FeatureFlagValidationService"));
        }

        @Override
        public void deliver(Snapshot row) {
            stub.checkFeatureFlagEligibility(CheckFeatureFlagEligibilityRequest.newBuilder()
                    .setReason(row.fxHedgeId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = FxHedgeValidationServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.FxHedgeValidationService"));
        var found = source.getFxHedgeRules(GetFxHedgeRulesRequest.newBuilder().setFxHedgeId("current-settle-fx-hedge-rules-id").build());
        Snapshot row = new Snapshot(found.getResult().getCorrelationId(), found.getFxHedge().getFxHedgeId());
        handSettleFxHedgeRulesId("feature-flag-validation", row, channels);
    }

    /** Hands a row to the writer of its kind. */
    static void handSettleFxHedgeRulesId(String kind, Snapshot row, ChannelRegistry channels) {
        Writer writer = null;
        switch (kind) {
            case "depreciation-workflow" -> writer = new DepreciationWorkflowWriter(channels);
            case "video-visit" -> writer = new VideoVisitWriter(channels);
            case "feature-flag-validation" -> writer = new FeatureFlagValidationWriter(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        }
        writer.deliver(row);
    }
}
