package com.acme.finance.ops.leasingpublisher;

import com.acme.budgeting.v1.BudgetValidationServiceGrpc;
import com.acme.budgeting.v1.CheckBudgetEligibilityRequest;
import com.acme.contracts.v1.GetObligationRatesRequest;
import com.acme.contracts.v1.ObligationCalculationServiceGrpc;
import com.acme.edgegateway.v1.CreateRouteBindingRequest;
import com.acme.edgegateway.v1.RouteBinding;
import com.acme.edgegateway.v1.RouteBindingServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.financeportal.v1.CloseChecklist;
import com.acme.financeportal.v1.CloseChecklistWorkflowServiceGrpc;
import com.acme.financeportal.v1.ResumeCloseChecklistWorkflowRequest;
import java.util.Map;

/** Reads acme.contracts.v1.ObligationCalculationService/GetObligationRates and hands what it keeps to the handoff of its kind. */
final class MirrorObligationRatesStatus {
    private MirrorObligationRatesStatus() {}

    /** What the job keeps of each GetObligationRates response. */
    record Snapshot(String status, String correlationId, String subject, String obligationId) {}

    /** Where the job hands each snapshot. */
    interface Handoff {
        void apply(Snapshot snapshot);
    }

    /** Hands snapshots to acme.edgegateway.v1.RouteBindingService. */
    static final class RouteBindingHandoff implements Handoff {
        private final RouteBindingServiceGrpc.RouteBindingServiceBlockingStub stub;

        RouteBindingHandoff(ChannelRegistry channels) {
            this.stub = RouteBindingServiceGrpc.newBlockingStub(channels.lookup("acme.edgegateway.v1.RouteBindingService"));
        }

        @Override
        public void apply(Snapshot snapshot) {
            stub.createRouteBinding(CreateRouteBindingRequest.newBuilder()
                    .setRouteBinding(RouteBinding.newBuilder().setName(snapshot.status()).setRouteBindingId(snapshot.correlationId()))
                    .build());
        }
    }

    /** Hands snapshots to acme.budgeting.v1.BudgetValidationService. */
    static final class BudgetValidationHandoff implements Handoff {
        private final BudgetValidationServiceGrpc.BudgetValidationServiceBlockingStub stub;

        BudgetValidationHandoff(ChannelRegistry channels) {
            this.stub = BudgetValidationServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.BudgetValidationService"));
        }

        @Override
        public void apply(Snapshot snapshot) {
            stub.checkBudgetEligibility(CheckBudgetEligibilityRequest.newBuilder()
                    .setReason(snapshot.status())
                    .build());
        }
    }

    /** Sends snapshots to acme.financeportal.v1.CloseChecklistWorkflowService. */
    static final class CloseChecklistWorkflowHandoff implements Handoff {
        private final CloseChecklistWorkflowServiceGrpc.CloseChecklistWorkflowServiceBlockingStub stub;

        CloseChecklistWorkflowHandoff(ChannelRegistry channels) {
            this.stub = CloseChecklistWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.financeportal.v1.CloseChecklistWorkflowService"));
        }

        @Override
        public void apply(Snapshot snapshot) {
            stub.resumeCloseChecklistWorkflow(ResumeCloseChecklistWorkflowRequest.newBuilder()
                    .setDetails(ResumeCloseChecklistWorkflowRequest.Details.newBuilder().setInitiatedBy(snapshot.subject()))
                    .setCloseChecklist(CloseChecklist.newBuilder().setNotes(snapshot.status()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = ObligationCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.contracts.v1.ObligationCalculationService"));
        var response = reader.getObligationRates(GetObligationRatesRequest.newBuilder().setObligationId("live-mirror-obligation-rates-status").build());
        Snapshot snapshot = new Snapshot(
                response.getResult().getStatus(),
                Text.normalize(response.getResult().getCorrelationId()),
                response.getObligation().getSubject(),
                response.getObligation().getObligationId());
        Map<String, Handoff> registry = Map.of(
                "route-binding", new RouteBindingHandoff(channels),
                "budget-validation", new BudgetValidationHandoff(channels),
                "close-checklist-workflow", new CloseChecklistWorkflowHandoff(channels));
        registry.get("close-checklist-workflow").apply(snapshot);
    }
}
