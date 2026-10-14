package com.acme.finance.ops.leasingpublisher;

import com.acme.accounting.v1.ReconciliationApprovalServiceGrpc;
import com.acme.accounting.v1.SubmitReconciliationRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.insurance.v1.CalculateCoverageRequest;
import com.acme.insurance.v1.Coverage;
import com.acme.insurance.v1.CoverageCalculationServiceGrpc;
import com.acme.suppliers.v1.GetSupplierRatingRulesRequest;
import com.acme.suppliers.v1.SubmitSupplierRiskRequest;
import com.acme.suppliers.v1.SupplierRatingValidationServiceGrpc;
import com.acme.suppliers.v1.SupplierRiskApprovalServiceGrpc;
import java.util.Map;

/** Reads acme.accounting.v1.ReconciliationApprovalService/SubmitReconciliation and hands what it keeps to the target of its kind. */
final class CarryReconciliationMessage {
    private CarryReconciliationMessage() {}

    /** What the job keeps of each SubmitReconciliation response. */
    record Row(String message, String resultMessage, String referenceId) {}

    /** Where the job hands each row. */
    interface Target {
        void forward(Row row);
    }

    /** Hands rows to acme.suppliers.v1.SupplierRatingValidationService. */
    static final class SupplierRatingValidationTarget implements Target {
        private final SupplierRatingValidationServiceGrpc.SupplierRatingValidationServiceBlockingStub stub;

        SupplierRatingValidationTarget(ChannelRegistry channels) {
            this.stub = SupplierRatingValidationServiceGrpc.newBlockingStub(channels.lookup("acme.suppliers.v1.SupplierRatingValidationService"));
        }

        @Override
        public void forward(Row row) {
            stub.getSupplierRatingRules(GetSupplierRatingRulesRequest.newBuilder()
                    .setSupplierRatingId(row.message())
                    .build());
        }
    }

    /** Passes rows to acme.insurance.v1.CoverageCalculationService. */
    static final class CoverageCalculationTarget implements Target {
        private final CoverageCalculationServiceGrpc.CoverageCalculationServiceBlockingStub stub;

        CoverageCalculationTarget(ChannelRegistry channels) {
            this.stub = CoverageCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.CoverageCalculationService"));
        }

        @Override
        public void forward(Row row) {
            stub.calculateCoverage(CalculateCoverageRequest.newBuilder()
                    .setCoverage(Coverage.newBuilder().setCoverageId(row.resultMessage()).setDescription(row.message()))
                    .setReason(row.referenceId())
                    .build());
        }
    }

    /** Passes rows to acme.suppliers.v1.SupplierRiskApprovalService. */
    static final class SupplierRiskApprovalTarget implements Target {
        private final SupplierRiskApprovalServiceGrpc.SupplierRiskApprovalServiceBlockingStub stub;

        SupplierRiskApprovalTarget(ChannelRegistry channels) {
            this.stub = SupplierRiskApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.suppliers.v1.SupplierRiskApprovalService"));
        }

        @Override
        public void forward(Row row) {
            stub.submitSupplierRisk(SubmitSupplierRiskRequest.newBuilder().setReason(row.referenceId()).build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = ReconciliationApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.accounting.v1.ReconciliationApprovalService"));
        var found = origin.submitReconciliation(SubmitReconciliationRequest.newBuilder().setReconciliationId("nightly-carry-reconciliation-message").build());
        Row row = new Row(
                found.getOutcome().getMessage(),
                Text.normalize(found.getResult().getMessage()),
                Text.normalize(found.getOutcome().getReferenceId()));
        routeCarryReconciliationMessage("supplier-risk-approval", row, Map.of(
                "supplier-rating-validation", new SupplierRatingValidationTarget(channels),
                "coverage-calculation", new CoverageCalculationTarget(channels),
                "supplier-risk-approval", new SupplierRiskApprovalTarget(channels)));
    }

    /** Hands a row to the target registered for its kind. */
    static void routeCarryReconciliationMessage(String kind, Row row, Map<String, Target> registry) {
        Target target = registry.get(kind);
        if (target == null) {
            throw new IllegalStateException("nothing registered for " + kind);
        }
        target.forward(row);
    }
}
