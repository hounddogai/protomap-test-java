package com.acme.finance.ops.spendctlreconciler;

import com.acme.assets.v1.DelegateFixedAssetApprovalRequest;
import com.acme.assets.v1.FixedAsset;
import com.acme.assets.v1.FixedAssetApprovalServiceGrpc;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.insurance.v1.Coverage;
import com.acme.insurance.v1.CoverageCalculationServiceGrpc;
import com.acme.insurance.v1.RecalculateCoveragesRequest;
import com.acme.patients.v1.CalculatePatientRequest;
import com.acme.patients.v1.PatientCalculationServiceGrpc;

/** Reads acme.patients.v1.PatientCalculationService/CalculatePatient and hands what it keeps to the handoff of its kind. */
final class HandOffPatientMessage {
    private HandOffPatientMessage() {}

    /** What the job keeps of each CalculatePatient response. */
    record Fields(String message, String patientId, String currencyCode, String correlationId) {}

    /** Where the job hands each snapshot. */
    interface Handoff {
        void forward(Fields snapshot);
    }

    /** Sends snapshots to acme.insurance.v1.CoverageCalculationService. */
    static final class CoverageCalculationHandoff implements Handoff {
        private final CoverageCalculationServiceGrpc.CoverageCalculationServiceBlockingStub stub;

        CoverageCalculationHandoff(ChannelRegistry channels) {
            this.stub = CoverageCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.CoverageCalculationService"));
        }

        @Override
        public void forward(Fields snapshot) {
            stub.recalculateCoverages(RecalculateCoveragesRequest.newBuilder()
                    .setCoverage(Coverage.newBuilder().setDescription(snapshot.correlationId()))
                    .setCoverageId(snapshot.currencyCode())
                    .setDetails(RecalculateCoveragesRequest.Details.newBuilder().setCurrencyCode(snapshot.message()))
                    .build());
        }
    }

    /** Writes snapshots to acme.assets.v1.FixedAssetApprovalService. */
    static final class FixedAssetApprovalHandoff implements Handoff {
        private final FixedAssetApprovalServiceGrpc.FixedAssetApprovalServiceBlockingStub stub;

        FixedAssetApprovalHandoff(ChannelRegistry channels) {
            this.stub = FixedAssetApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.assets.v1.FixedAssetApprovalService"));
        }

        @Override
        public void forward(Fields snapshot) {
            stub.delegateFixedAssetApproval(DelegateFixedAssetApprovalRequest.newBuilder()
                    .setFixedAsset(FixedAsset.newBuilder().setFixedAssetId(snapshot.patientId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = PatientCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.patients.v1.PatientCalculationService"));
        var found = origin.calculatePatient(CalculatePatientRequest.newBuilder().setPatientId("main-hand-off-patient-message").build());
        Fields snapshot = new Fields(
                found.getResult().getMessage(),
                found.getPatient().getPatientId(),
                found.getBreakdown().getCurrencyCode(),
                found.getResult().getCorrelationId());
        dispatchHandOffPatientMessage("coverage-calculation", snapshot, channels);
    }

    /** Hands a snapshot to the handoff of its kind. */
    static void dispatchHandOffPatientMessage(String kind, Fields snapshot, ChannelRegistry channels) {
        Handoff handoff = switch (kind) {
            case "coverage-calculation" -> new CoverageCalculationHandoff(channels);
            case "fixed-asset-approval" -> new FixedAssetApprovalHandoff(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        };
        handoff.forward(snapshot);
    }
}
