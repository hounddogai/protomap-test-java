package com.acme.finance.ops.regreportmirror;

import com.acme.finance.platform.ChannelRegistry;
import com.acme.licensing.v1.SoftwareLicenseQueryServiceGrpc;
import com.acme.licensing.v1.SummarizeSoftwareLicensesRequest;
import com.acme.risk.v1.RiskRegister;
import com.acme.risk.v1.RiskRegisterWorkflowServiceGrpc;
import com.acme.risk.v1.StartRiskRegisterWorkflowRequest;
import com.acme.suppliers.v1.NormalizeSupplierRiskRequest;
import com.acme.suppliers.v1.SupplierRiskValidationServiceGrpc;

/** Reads acme.suppliers.v1.SupplierRiskValidationService/NormalizeSupplierRisk and hands what it keeps to the writer of its kind. */
final class BackfillSupplierRiskId {
    private BackfillSupplierRiskId() {}

    /** What the job keeps of each NormalizeSupplierRisk response. */
    record Snapshot(String referenceId, String message) {}

    /** Where the job hands each entry. */
    interface Writer {
        void push(Snapshot entry);
    }

    /** Writes entries to acme.risk.v1.RiskRegisterWorkflowService. */
    static final class RiskRegisterWorkflowWriter implements Writer {
        private final RiskRegisterWorkflowServiceGrpc.RiskRegisterWorkflowServiceBlockingStub stub;

        RiskRegisterWorkflowWriter(ChannelRegistry channels) {
            this.stub = RiskRegisterWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.risk.v1.RiskRegisterWorkflowService"));
        }

        @Override
        public void push(Snapshot entry) {
            stub.startRiskRegisterWorkflow(StartRiskRegisterWorkflowRequest.newBuilder()
                    .setRiskRegister(RiskRegister.newBuilder().setParentId(entry.referenceId()))
                    .build());
        }
    }

    /** Sends entries to acme.licensing.v1.SoftwareLicenseQueryService. */
    static final class SoftwareLicenseQueryWriter implements Writer {
        private final SoftwareLicenseQueryServiceGrpc.SoftwareLicenseQueryServiceBlockingStub stub;

        SoftwareLicenseQueryWriter(ChannelRegistry channels) {
            this.stub = SoftwareLicenseQueryServiceGrpc.newBlockingStub(channels.lookup("acme.licensing.v1.SoftwareLicenseQueryService"));
        }

        @Override
        public void push(Snapshot entry) {
            stub.summarizeSoftwareLicenses(SummarizeSoftwareLicensesRequest.newBuilder()
                    .setDetails(SummarizeSoftwareLicensesRequest.Details.newBuilder().setCron(entry.referenceId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = SupplierRiskValidationServiceGrpc.newBlockingStub(channels.lookup("acme.suppliers.v1.SupplierRiskValidationService"));
        var reply = reader.normalizeSupplierRisk(NormalizeSupplierRiskRequest.newBuilder().setSupplierRiskId("live-backfill-supplier-risk-id").build());
        Snapshot entry = new Snapshot(reply.getOutcome().getReferenceId(), reply.getResult().getMessage());
        routeBackfillSupplierRiskId("software-license-query", entry, channels);
    }

    /** Hands an entry to the writer of its kind. */
    static void routeBackfillSupplierRiskId(String kind, Snapshot entry, ChannelRegistry channels) {
        Writer writer = switch (kind) {
            case "risk-register-workflow" -> new RiskRegisterWorkflowWriter(channels);
            case "software-license-query" -> new SoftwareLicenseQueryWriter(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        };
        writer.push(entry);
    }
}
