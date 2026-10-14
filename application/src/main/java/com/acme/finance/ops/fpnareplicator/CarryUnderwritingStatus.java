package com.acme.finance.ops.fpnareplicator;

import com.acme.finance.platform.ChannelRegistry;
import com.acme.insurance.v1.TerminateUnderwritingRequest;
import com.acme.insurance.v1.UnderwritingLifecycleServiceGrpc;
import com.acme.ledger.v1.JournalEntry;
import com.acme.ledger.v1.JournalEntryValidationServiceGrpc;
import com.acme.ledger.v1.LintJournalEntriesRequest;
import com.acme.payroll.v1.DeductionValidationServiceGrpc;
import com.acme.payroll.v1.ScoreDeductionRequest;
import com.acme.risk.v1.Exposure;
import com.acme.risk.v1.ExposureApprovalServiceGrpc;
import com.acme.risk.v1.RecallExposureRequest;

/** Reads acme.insurance.v1.UnderwritingLifecycleService/TerminateUnderwriting and hands what it keeps to the target of its kind. */
final class CarryUnderwritingStatus {
    private CarryUnderwritingStatus() {}

    /** What the job keeps of each TerminateUnderwriting response. */
    record Extract(String status, String referenceId, String correlationId, String message) {}

    /** Hands each entry on, after noting it. */
    abstract static class Target {
        final void forward(Extract entry) {
            System.out.println("handing off " + entry.status());
            perform(entry);
        }

        protected abstract void perform(Extract entry);
    }

    /** Writes entries to acme.risk.v1.ExposureApprovalService. */
    static final class ExposureApprovalTarget extends Target {
        private final ExposureApprovalServiceGrpc.ExposureApprovalServiceBlockingStub stub;

        ExposureApprovalTarget(ChannelRegistry channels) {
            this.stub = ExposureApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.risk.v1.ExposureApprovalService"));
        }

        @Override
        protected void perform(Extract entry) {
            stub.recallExposure(RecallExposureRequest.newBuilder()
                    .setExposure(Exposure.newBuilder().setExposureId(entry.status()))
                    .build());
        }
    }

    /** Writes entries to acme.ledger.v1.JournalEntryValidationService. */
    static final class JournalEntryValidationTarget extends Target {
        private final JournalEntryValidationServiceGrpc.JournalEntryValidationServiceBlockingStub stub;

        JournalEntryValidationTarget(ChannelRegistry channels) {
            this.stub = JournalEntryValidationServiceGrpc.newBlockingStub(channels.lookup("acme.ledger.v1.JournalEntryValidationService"));
        }

        @Override
        protected void perform(Extract entry) {
            stub.lintJournalEntries(LintJournalEntriesRequest.newBuilder()
                    .setJournalEntry(JournalEntry.newBuilder().setNumber(entry.referenceId()))
                    .setReason(entry.status())
                    .build());
        }
    }

    /** Passes entries to acme.payroll.v1.DeductionValidationService. */
    static final class DeductionValidationTarget extends Target {
        private final DeductionValidationServiceGrpc.DeductionValidationServiceBlockingStub stub;

        DeductionValidationTarget(ChannelRegistry channels) {
            this.stub = DeductionValidationServiceGrpc.newBlockingStub(channels.lookup("acme.payroll.v1.DeductionValidationService"));
        }

        @Override
        protected void perform(Extract entry) {
            stub.scoreDeduction(ScoreDeductionRequest.newBuilder().setDeductionId(entry.referenceId()).build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = UnderwritingLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.UnderwritingLifecycleService"));
        var response = source.terminateUnderwriting(TerminateUnderwritingRequest.newBuilder().setUnderwritingId("nightly-carry-underwriting-status").build());
        Extract entry = new Extract(
                response.getResult().getStatus(),
                response.getOutcome().getReferenceId(),
                response.getResult().getCorrelationId(),
                response.getOutcome().getMessage());
        Target target = new JournalEntryValidationTarget(channels);
        target.forward(entry);
    }
}
