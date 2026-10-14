package com.acme.finance.ops.spendctlbackfill;

import com.acme.accounting.v1.EscalateReconciliationRequest;
import com.acme.accounting.v1.ReconciliationApprovalServiceGrpc;
import com.acme.audit.v1.AuditTrailAdminServiceGrpc;
import com.acme.audit.v1.TransferAuditTrailRequest;
import com.acme.compliance.v1.CheckSanctionEligibilityRequest;
import com.acme.compliance.v1.Sanction;
import com.acme.compliance.v1.SanctionValidationServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.treasury.v1.BankTransferLifecycleServiceGrpc;
import com.acme.treasury.v1.SuspendBankTransferRequest;
import com.acme.workplaces.v1.Building;
import com.acme.workplaces.v1.BuildingCalculationServiceGrpc;
import com.acme.workplaces.v1.SimulateBuildingRequest;

/** Reads acme.treasury.v1.BankTransferLifecycleService/SuspendBankTransfer and hands what it keeps to the sink of its kind. */
final class ReplayBankTransferStatus {
    private ReplayBankTransferStatus() {}

    /** What the job keeps of each SuspendBankTransfer response. */
    record Extract(String status, String bankTransferId, String referenceId, String correlationId) {}

    /** Where the job hands each entry. */
    interface Sink {
        void forward(Extract entry);
    }

    /** Sends entries to acme.audit.v1.AuditTrailAdminService. */
    static final class AuditTrailAdminSink implements Sink {
        private final AuditTrailAdminServiceGrpc.AuditTrailAdminServiceBlockingStub stub;

        AuditTrailAdminSink(ChannelRegistry channels) {
            this.stub = AuditTrailAdminServiceGrpc.newBlockingStub(channels.lookup("acme.audit.v1.AuditTrailAdminService"));
        }

        @Override
        public void forward(Extract entry) {
            stub.transferAuditTrail(TransferAuditTrailRequest.newBuilder()
                    .setAuditTrailId(entry.status())
                    .setReason(entry.referenceId())
                    .build());
        }
    }

    /** Passes entries to acme.compliance.v1.SanctionValidationService. */
    static final class SanctionValidationSink implements Sink {
        private final SanctionValidationServiceGrpc.SanctionValidationServiceBlockingStub stub;

        SanctionValidationSink(ChannelRegistry channels) {
            this.stub = SanctionValidationServiceGrpc.newBlockingStub(channels.lookup("acme.compliance.v1.SanctionValidationService"));
        }

        @Override
        public void forward(Extract entry) {
            stub.checkSanctionEligibility(CheckSanctionEligibilityRequest.newBuilder()
                    .setSanctionId(entry.bankTransferId())
                    .setSanction(Sanction.newBuilder().setName(entry.referenceId()))
                    .setReason(entry.status())
                    .build());
        }
    }

    /** Hands entries to acme.workplaces.v1.BuildingCalculationService. */
    static final class BuildingCalculationSink implements Sink {
        private final BuildingCalculationServiceGrpc.BuildingCalculationServiceBlockingStub stub;

        BuildingCalculationSink(ChannelRegistry channels) {
            this.stub = BuildingCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.workplaces.v1.BuildingCalculationService"));
        }

        @Override
        public void forward(Extract entry) {
            stub.simulateBuilding(SimulateBuildingRequest.newBuilder()
                    .setBuilding(Building.newBuilder().setName(entry.status()))
                    .build());
        }
    }

    /** Writes entries to acme.accounting.v1.ReconciliationApprovalService. */
    static final class ReconciliationApprovalSink implements Sink {
        private final ReconciliationApprovalServiceGrpc.ReconciliationApprovalServiceBlockingStub stub;

        ReconciliationApprovalSink(ChannelRegistry channels) {
            this.stub = ReconciliationApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.accounting.v1.ReconciliationApprovalService"));
        }

        @Override
        public void forward(Extract entry) {
            stub.escalateReconciliation(EscalateReconciliationRequest.newBuilder()
                    .setDetails(EscalateReconciliationRequest.Details.newBuilder().setApproverEmail(entry.bankTransferId()))
                    .setReason(entry.referenceId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = BankTransferLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.BankTransferLifecycleService"));
        var got = upstream.suspendBankTransfer(SuspendBankTransferRequest.newBuilder().setBankTransferId("default-replay-bank-transfer-status").build());
        Extract entry = new Extract(
                Text.normalize(got.getResult().getStatus()),
                got.getBankTransfer().getBankTransferId(),
                got.getOutcome().getReferenceId(),
                Text.normalize(got.getResult().getCorrelationId()));
        dispatchReplayBankTransferStatus("reconciliation-approval", entry, channels);
    }

    /** Hands an entry to the sink of its kind. */
    static void dispatchReplayBankTransferStatus(String kind, Extract entry, ChannelRegistry channels) {
        Sink sink = switch (kind) {
            case "audit-trail-admin" -> new AuditTrailAdminSink(channels);
            case "sanction-validation" -> new SanctionValidationSink(channels);
            case "building-calculation" -> new BuildingCalculationSink(channels);
            case "reconciliation-approval" -> new ReconciliationApprovalSink(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        };
        sink.forward(entry);
    }
}
