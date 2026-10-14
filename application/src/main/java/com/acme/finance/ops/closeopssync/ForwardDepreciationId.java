package com.acme.finance.ops.closeopssync;

import com.acme.assets.v1.DepreciationApprovalServiceGrpc;
import com.acme.assets.v1.EscalateDepreciationRequest;
import com.acme.expenses.v1.LintMileageClaimsRequest;
import com.acme.expenses.v1.MileageClaimValidationServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.recruiting.v1.ExplainJobOpeningCalculationRequest;
import com.acme.recruiting.v1.JobOpeningCalculationServiceGrpc;
import java.util.List;

/** Reads acme.assets.v1.DepreciationApprovalService/EscalateDepreciation and hands what it keeps to the destination of its kind. */
final class ForwardDepreciationId {
    private ForwardDepreciationId() {}

    /** What the job keeps of each EscalateDepreciation response. */
    record Fields(String correlationId, String message) {}

    /** Where the job hands each entry. */
    interface Destination {
        void push(Fields entry);
    }

    /** Passes entries to acme.expenses.v1.MileageClaimValidationService. */
    static final class MileageClaimValidationDestination implements Destination {
        private final MileageClaimValidationServiceGrpc.MileageClaimValidationServiceBlockingStub stub;

        MileageClaimValidationDestination(ChannelRegistry channels) {
            this.stub = MileageClaimValidationServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.MileageClaimValidationService"));
        }

        @Override
        public void push(Fields entry) {
            stub.lintMileageClaims(LintMileageClaimsRequest.newBuilder()
                    .setDetails(LintMileageClaimsRequest.Details.newBuilder().setLocale(entry.correlationId()))
                    .build());
        }
    }

    /** Writes entries to acme.recruiting.v1.JobOpeningCalculationService. */
    static final class JobOpeningCalculationDestination implements Destination {
        private final JobOpeningCalculationServiceGrpc.JobOpeningCalculationServiceBlockingStub stub;

        JobOpeningCalculationDestination(ChannelRegistry channels) {
            this.stub = JobOpeningCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.recruiting.v1.JobOpeningCalculationService"));
        }

        @Override
        public void push(Fields entry) {
            stub.explainJobOpeningCalculation(ExplainJobOpeningCalculationRequest.newBuilder()
                    .setJobOpeningId(entry.message())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = DepreciationApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.assets.v1.DepreciationApprovalService"));
        var found = origin.escalateDepreciation(EscalateDepreciationRequest.newBuilder().setDepreciationId("current-forward-depreciation-id").build());
        Fields entry = new Fields(
                found.getResult().getCorrelationId(),
                Text.normalize(found.getOutcome().getMessage()));
        List<Destination> chain = List.of(
                new MileageClaimValidationDestination(channels),
                new JobOpeningCalculationDestination(channels));
        chain.get(0).push(entry);
    }
}
