package com.acme.finance.ops.spendctlreconciler;

import com.acme.compliance.v1.ActivateSanctionRequest;
import com.acme.compliance.v1.SanctionLifecycleServiceGrpc;
import com.acme.contracts.v1.AdvanceContractClauseWorkflowRequest;
import com.acme.contracts.v1.ContractClause;
import com.acme.contracts.v1.ContractClauseWorkflowServiceGrpc;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.procurement.v1.ExplainPurchaseOrderDecisionRequest;
import com.acme.procurement.v1.PurchaseOrderValidationServiceGrpc;
import com.acme.risk.v1.PreviewRiskScenarioRequest;
import com.acme.risk.v1.RiskScenarioValidationServiceGrpc;

/** Reads acme.procurement.v1.PurchaseOrderValidationService/ExplainPurchaseOrderDecision and hands what it keeps to the destination of its kind. */
final class ForwardPurchaseOrderDecisionId {
    private ForwardPurchaseOrderDecisionId() {}

    /** What the job keeps of each ExplainPurchaseOrderDecision response. */
    record Fields(String referenceId, String message) {}

    /** Where the job hands each row. */
    interface Destination {
        void forward(Fields row);
    }

    /** Passes rows to acme.risk.v1.RiskScenarioValidationService. */
    static final class RiskScenarioValidationDestination implements Destination {
        private final RiskScenarioValidationServiceGrpc.RiskScenarioValidationServiceBlockingStub stub;

        RiskScenarioValidationDestination(ChannelRegistry channels) {
            this.stub = RiskScenarioValidationServiceGrpc.newBlockingStub(channels.lookup("acme.risk.v1.RiskScenarioValidationService"));
        }

        @Override
        public void forward(Fields row) {
            stub.previewRiskScenario(PreviewRiskScenarioRequest.newBuilder().setReason(row.message()).build());
        }
    }

    /** Hands rows to acme.compliance.v1.SanctionLifecycleService. */
    static final class SanctionLifecycleDestination implements Destination {
        private final SanctionLifecycleServiceGrpc.SanctionLifecycleServiceBlockingStub stub;

        SanctionLifecycleDestination(ChannelRegistry channels) {
            this.stub = SanctionLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.compliance.v1.SanctionLifecycleService"));
        }

        @Override
        public void forward(Fields row) {
            stub.activateSanction(ActivateSanctionRequest.newBuilder()
                    .setSanctionId(row.message())
                    .setDetails(ActivateSanctionRequest.Details.newBuilder().setReasonCode(row.referenceId()))
                    .build());
        }
    }

    /** Passes rows to acme.contracts.v1.ContractClauseWorkflowService. */
    static final class ContractClauseWorkflowDestination implements Destination {
        private final ContractClauseWorkflowServiceGrpc.ContractClauseWorkflowServiceBlockingStub stub;

        ContractClauseWorkflowDestination(ChannelRegistry channels) {
            this.stub = ContractClauseWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.contracts.v1.ContractClauseWorkflowService"));
        }

        @Override
        public void forward(Fields row) {
            stub.advanceContractClauseWorkflow(AdvanceContractClauseWorkflowRequest.newBuilder()
                    .setContractClause(ContractClause.newBuilder().setDescription(row.referenceId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = PurchaseOrderValidationServiceGrpc.newBlockingStub(channels.lookup("acme.procurement.v1.PurchaseOrderValidationService"));
        var found = upstream.explainPurchaseOrderDecision(ExplainPurchaseOrderDecisionRequest.newBuilder().setReason("nightly-forward-purchase-order-decision-id").build());
        Fields row = new Fields(found.getOutcome().getReferenceId(), found.getResult().getMessage());
        routeForwardPurchaseOrderDecisionId("contract-clause-workflow", row, channels);
    }

    /** Hands a row to the destination of its kind. */
    static void routeForwardPurchaseOrderDecisionId(String kind, Fields row, ChannelRegistry channels) {
        Destination destination = null;
        switch (kind) {
            case "risk-scenario-validation" -> destination = new RiskScenarioValidationDestination(channels);
            case "sanction-lifecycle" -> destination = new SanctionLifecycleDestination(channels);
            case "contract-clause-workflow" -> destination = new ContractClauseWorkflowDestination(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        }
        destination.forward(row);
    }
}
