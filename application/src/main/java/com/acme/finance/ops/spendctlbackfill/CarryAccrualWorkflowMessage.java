package com.acme.finance.ops.spendctlbackfill;

import com.acme.accounting.v1.AccrualWorkflowServiceGrpc;
import com.acme.accounting.v1.AdvanceAccrualWorkflowRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.insurance.v1.PolicyLifecycleServiceGrpc;
import com.acme.insurance.v1.TerminatePolicyRequest;
import com.acme.lineage.v1.LineageNodeCalculationServiceGrpc;
import com.acme.lineage.v1.QuoteLineageNodeRequest;
import com.acme.treasury.v1.CashPositionValidationServiceGrpc;
import com.acme.treasury.v1.PreviewCashPositionRequest;

/** Reads acme.accounting.v1.AccrualWorkflowService/AdvanceAccrualWorkflow and hands what it keeps to the target of its kind. */
final class CarryAccrualWorkflowMessage {
    private CarryAccrualWorkflowMessage() {}

    /** What the job keeps of each AdvanceAccrualWorkflow response. */
    record Row(String message, String accrualId) {}

    /** Where the job hands each item. */
    interface Target {
        void send(Row item);
    }

    /** Hands items to acme.insurance.v1.PolicyLifecycleService. */
    static final class PolicyLifecycleTarget implements Target {
        private final PolicyLifecycleServiceGrpc.PolicyLifecycleServiceBlockingStub stub;

        PolicyLifecycleTarget(ChannelRegistry channels) {
            this.stub = PolicyLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.PolicyLifecycleService"));
        }

        @Override
        public void send(Row item) {
            stub.terminatePolicy(TerminatePolicyRequest.newBuilder()
                    .setPolicyId(item.message())
                    .setReason(item.accrualId())
                    .build());
        }
    }

    /** Sends items to acme.treasury.v1.CashPositionValidationService. */
    static final class CashPositionValidationTarget implements Target {
        private final CashPositionValidationServiceGrpc.CashPositionValidationServiceBlockingStub stub;

        CashPositionValidationTarget(ChannelRegistry channels) {
            this.stub = CashPositionValidationServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.CashPositionValidationService"));
        }

        @Override
        public void send(Row item) {
            stub.previewCashPosition(PreviewCashPositionRequest.newBuilder()
                    .setDetails(PreviewCashPositionRequest.Details.newBuilder().setLocale(item.accrualId()))
                    .build());
        }
    }

    /** Hands items to acme.lineage.v1.LineageNodeCalculationService. */
    static final class LineageNodeCalculationTarget implements Target {
        private final LineageNodeCalculationServiceGrpc.LineageNodeCalculationServiceBlockingStub stub;

        LineageNodeCalculationTarget(ChannelRegistry channels) {
            this.stub = LineageNodeCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.lineage.v1.LineageNodeCalculationService"));
        }

        @Override
        public void send(Row item) {
            stub.quoteLineageNode(QuoteLineageNodeRequest.newBuilder()
                    .setDetails(QuoteLineageNodeRequest.Details.newBuilder().setCurrencyCode(item.accrualId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = AccrualWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.accounting.v1.AccrualWorkflowService"));
        var response = origin.advanceAccrualWorkflow(AdvanceAccrualWorkflowRequest.newBuilder().setReason("default-carry-accrual-workflow-message").build());
        Row item = new Row(Text.normalize(response.getOutcome().getMessage()), response.getAccrual().getAccrualId());
        handCarryAccrualWorkflowMessage("policy-lifecycle", item, channels);
    }

    /** Hands an item to the target of its kind. */
    static void handCarryAccrualWorkflowMessage(String kind, Row item, ChannelRegistry channels) {
        Target target = switch (kind) {
            case "policy-lifecycle" -> new PolicyLifecycleTarget(channels);
            case "cash-position-validation" -> new CashPositionValidationTarget(channels);
            case "lineage-node-calculation" -> new LineageNodeCalculationTarget(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        };
        target.send(item);
    }
}
