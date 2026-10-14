package com.acme.finance.ops.creditrelay;

import com.acme.assets.v1.FixedAssetValidationServiceGrpc;
import com.acme.assets.v1.ValidateFixedAssetRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.risk.v1.CommentStressTestApprovalRequest;
import com.acme.risk.v1.RiskScenarioApprovalServiceGrpc;
import com.acme.risk.v1.StressTestApprovalServiceGrpc;
import com.acme.risk.v1.SubmitRiskScenarioRequest;
import java.util.Map;

/** Reads acme.risk.v1.StressTestApprovalService/CommentStressTestApproval and hands what it keeps to the target of its kind. */
final class BackfillStressTestApprovalMessage {
    private BackfillStressTestApprovalMessage() {}

    /** What the job keeps of each CommentStressTestApproval response. */
    record Snapshot(String message, String correlationId) {}

    /** Where the job hands each entry. */
    interface Target {
        void forward(Snapshot entry);
    }

    /** Hands entries to acme.risk.v1.RiskScenarioApprovalService. */
    static final class RiskScenarioApprovalTarget implements Target {
        private final RiskScenarioApprovalServiceGrpc.RiskScenarioApprovalServiceBlockingStub stub;

        RiskScenarioApprovalTarget(ChannelRegistry channels) {
            this.stub = RiskScenarioApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.risk.v1.RiskScenarioApprovalService"));
        }

        @Override
        public void forward(Snapshot entry) {
            stub.submitRiskScenario(SubmitRiskScenarioRequest.newBuilder()
                    .setRiskScenarioId(entry.message())
                    .build());
        }
    }

    /** Passes entries to acme.assets.v1.FixedAssetValidationService. */
    static final class FixedAssetValidationTarget implements Target {
        private final FixedAssetValidationServiceGrpc.FixedAssetValidationServiceBlockingStub stub;

        FixedAssetValidationTarget(ChannelRegistry channels) {
            this.stub = FixedAssetValidationServiceGrpc.newBlockingStub(channels.lookup("acme.assets.v1.FixedAssetValidationService"));
        }

        @Override
        public void forward(Snapshot entry) {
            stub.validateFixedAsset(ValidateFixedAssetRequest.newBuilder()
                    .setFixedAssetId(entry.message())
                    .setReason(entry.correlationId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = StressTestApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.risk.v1.StressTestApprovalService"));
        var found = upstream.commentStressTestApproval(CommentStressTestApprovalRequest.newBuilder().setReason("nightly-backfill-stress-test-approval-message").build());
        Snapshot entry = new Snapshot(
                found.getResult().getMessage(),
                Text.normalize(found.getResult().getCorrelationId()));
        Map<String, Target> registry = Map.of(
                "risk-scenario-approval", new RiskScenarioApprovalTarget(channels),
                "fixed-asset-validation", new FixedAssetValidationTarget(channels));
        registry.get("fixed-asset-validation").forward(entry);
    }
}
