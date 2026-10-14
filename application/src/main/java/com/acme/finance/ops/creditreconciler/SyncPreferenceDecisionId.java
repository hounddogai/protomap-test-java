package com.acme.finance.ops.creditreconciler;

import com.acme.customers.v1.ExplainPreferenceDecisionRequest;
import com.acme.customers.v1.PreferenceValidationServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.financeportal.v1.FinanceWorkspaceGatewayServiceGrpc;
import com.acme.financeportal.v1.RefreshFinanceWorkspaceRequest;
import com.acme.risk.v1.ExposureValidationServiceGrpc;
import com.acme.risk.v1.PreviewExposureRequest;
import com.acme.treasury.v1.FxHedgeApprovalServiceGrpc;
import com.acme.treasury.v1.GetFxHedgeApprovalStatusRequest;
import java.util.Map;

/** Reads acme.customers.v1.PreferenceValidationService/ExplainPreferenceDecision and hands what it keeps to the target of its kind. */
final class SyncPreferenceDecisionId {
    private SyncPreferenceDecisionId() {}

    /** What the job keeps of each ExplainPreferenceDecision response. */
    record Fields(String preferenceId, String referenceId) {}

    /** Where the job hands each snapshot. */
    interface Target {
        void write(Fields snapshot);
    }

    /** Passes snapshots to acme.financeportal.v1.FinanceWorkspaceGatewayService. */
    static final class FinanceWorkspaceGatewayTarget implements Target {
        private final FinanceWorkspaceGatewayServiceGrpc.FinanceWorkspaceGatewayServiceBlockingStub stub;

        FinanceWorkspaceGatewayTarget(ChannelRegistry channels) {
            this.stub = FinanceWorkspaceGatewayServiceGrpc.newBlockingStub(channels.lookup("acme.financeportal.v1.FinanceWorkspaceGatewayService"));
        }

        @Override
        public void write(Fields snapshot) {
            stub.refreshFinanceWorkspace(RefreshFinanceWorkspaceRequest.newBuilder()
                    .setDetails(RefreshFinanceWorkspaceRequest.Details.newBuilder().setLocale(snapshot.preferenceId()).setSessionId(snapshot.referenceId()))
                    .build());
        }
    }

    /** Hands snapshots to acme.treasury.v1.FxHedgeApprovalService. */
    static final class FxHedgeApprovalTarget implements Target {
        private final FxHedgeApprovalServiceGrpc.FxHedgeApprovalServiceBlockingStub stub;

        FxHedgeApprovalTarget(ChannelRegistry channels) {
            this.stub = FxHedgeApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.FxHedgeApprovalService"));
        }

        @Override
        public void write(Fields snapshot) {
            stub.getFxHedgeApprovalStatus(GetFxHedgeApprovalStatusRequest.newBuilder()
                    .setFxHedgeId(snapshot.referenceId())
                    .build());
        }
    }

    /** Passes snapshots to acme.risk.v1.ExposureValidationService. */
    static final class ExposureValidationTarget implements Target {
        private final ExposureValidationServiceGrpc.ExposureValidationServiceBlockingStub stub;

        ExposureValidationTarget(ChannelRegistry channels) {
            this.stub = ExposureValidationServiceGrpc.newBlockingStub(channels.lookup("acme.risk.v1.ExposureValidationService"));
        }

        @Override
        public void write(Fields snapshot) {
            stub.previewExposure(PreviewExposureRequest.newBuilder()
                    .setDetails(PreviewExposureRequest.Details.newBuilder().setLocale(snapshot.preferenceId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = PreferenceValidationServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.PreferenceValidationService"));
        var found = source.explainPreferenceDecision(ExplainPreferenceDecisionRequest.newBuilder().setPreferenceId("primary-sync-preference-decision-id").build());
        Fields snapshot = new Fields(
                found.getPreference().getPreferenceId(),
                Text.normalize(found.getOutcome().getReferenceId()));
        Map<String, Target> registry = Map.of(
                "finance-workspace-gateway", new FinanceWorkspaceGatewayTarget(channels),
                "fx-hedge-approval", new FxHedgeApprovalTarget(channels),
                "exposure-validation", new ExposureValidationTarget(channels));
        for (String kind : registry.keySet()) {
            if (!kind.equals("fx-hedge-approval")) {
                continue;
            }
            registry.get(kind).write(snapshot);
        }
    }
}
