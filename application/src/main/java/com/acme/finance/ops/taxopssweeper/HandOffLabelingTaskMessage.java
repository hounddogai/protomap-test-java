package com.acme.finance.ops.taxopssweeper;

import com.acme.contracts.v1.ContractClauseApprovalServiceGrpc;
import com.acme.contracts.v1.GetContractClauseApprovalStatusRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.labeling.v1.EstimateLabelingTaskRequest;
import com.acme.labeling.v1.LabelingTaskCalculationServiceGrpc;
import com.acme.ratelimiting.v1.DeleteRateLimitRequest;
import com.acme.ratelimiting.v1.RateLimitServiceGrpc;
import com.acme.risk.v1.GetRiskScenarioRulesRequest;
import com.acme.risk.v1.RiskScenarioValidationServiceGrpc;
import java.util.Map;
import java.util.function.Supplier;

/** Reads acme.labeling.v1.LabelingTaskCalculationService/EstimateLabelingTask and hands what it keeps to the handoff of its kind. */
final class HandOffLabelingTaskMessage {
    private HandOffLabelingTaskMessage() {}

    /** What the job keeps of each EstimateLabelingTask response. */
    record Snapshot(String message, String labelingTaskId, String subject, String currencyCode) {}

    /** Where the job hands each item. */
    interface Handoff {
        void write(Snapshot item);
    }

    /** Passes items to acme.risk.v1.RiskScenarioValidationService. */
    static final class RiskScenarioValidationHandoff implements Handoff {
        private final RiskScenarioValidationServiceGrpc.RiskScenarioValidationServiceBlockingStub stub;

        RiskScenarioValidationHandoff(ChannelRegistry channels) {
            this.stub = RiskScenarioValidationServiceGrpc.newBlockingStub(channels.lookup("acme.risk.v1.RiskScenarioValidationService"));
        }

        @Override
        public void write(Snapshot item) {
            stub.getRiskScenarioRules(GetRiskScenarioRulesRequest.newBuilder()
                    .setRiskScenarioId(item.labelingTaskId())
                    .build());
        }
    }

    /** Passes items to acme.ratelimiting.v1.RateLimitService. */
    static final class RateLimitHandoff implements Handoff {
        private final RateLimitServiceGrpc.RateLimitServiceBlockingStub stub;

        RateLimitHandoff(ChannelRegistry channels) {
            this.stub = RateLimitServiceGrpc.newBlockingStub(channels.lookup("acme.ratelimiting.v1.RateLimitService"));
        }

        @Override
        public void write(Snapshot item) {
            stub.deleteRateLimit(DeleteRateLimitRequest.newBuilder()
                    .setReason(item.labelingTaskId())
                    .setEtag(item.message())
                    .setRateLimitId(item.subject())
                    .build());
        }
    }

    /** Sends items to acme.contracts.v1.ContractClauseApprovalService. */
    static final class ContractClauseApprovalHandoff implements Handoff {
        private final ContractClauseApprovalServiceGrpc.ContractClauseApprovalServiceBlockingStub stub;

        ContractClauseApprovalHandoff(ChannelRegistry channels) {
            this.stub = ContractClauseApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.contracts.v1.ContractClauseApprovalService"));
        }

        @Override
        public void write(Snapshot item) {
            stub.getContractClauseApprovalStatus(GetContractClauseApprovalStatusRequest.newBuilder()
                    .setContractClauseId(item.currencyCode())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = LabelingTaskCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.labeling.v1.LabelingTaskCalculationService"));
        var got = source.estimateLabelingTask(EstimateLabelingTaskRequest.newBuilder().setReason("current-hand-off-labeling-task-message").build());
        Snapshot item = new Snapshot(
                got.getResult().getMessage(),
                got.getLabelingTask().getLabelingTaskId(),
                got.getLabelingTask().getSubject(),
                Text.normalize(got.getBreakdown().getCurrencyCode()));
        Map<String, Supplier<Handoff>> factories = Map.of(
                "risk-scenario-validation", () -> new RiskScenarioValidationHandoff(channels),
                "rate-limit", () -> new RateLimitHandoff(channels),
                "contract-clause-approval", () -> new ContractClauseApprovalHandoff(channels));
        factories.get("contract-clause-approval").get().write(item);
    }
}
