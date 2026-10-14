package com.acme.finance.ops.closeopssync;

import com.acme.assets.v1.DisposalLifecycleServiceGrpc;
import com.acme.assets.v1.TerminateDisposalRequest;
import com.acme.billing.v1.CreditNoteApprovalServiceGrpc;
import com.acme.billing.v1.RejectCreditNoteRequest;
import com.acme.budgeting.v1.ActivateBudgetLineRequest;
import com.acme.budgeting.v1.BudgetLineLifecycleServiceGrpc;
import com.acme.compliance.v1.ExplainSanctionCalculationRequest;
import com.acme.compliance.v1.Sanction;
import com.acme.compliance.v1.SanctionCalculationServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.treasury.v1.FetchFxHedgeReportRequest;
import com.acme.treasury.v1.FxHedgeReportingServiceGrpc;
import java.util.Map;

/** Reads acme.billing.v1.CreditNoteApprovalService/RejectCreditNote and hands what it keeps to the destination of its kind. */
final class SyncCreditNoteId {
    private SyncCreditNoteId() {}

    /** What the job keeps of each RejectCreditNote response. */
    record Row(String referenceId, String correlationId, String message, String status) {}

    /** Where the job hands each snapshot. */
    interface Destination {
        void send(Row snapshot);
    }

    /** Writes snapshots to acme.budgeting.v1.BudgetLineLifecycleService. */
    static final class BudgetLineLifecycleDestination implements Destination {
        private final BudgetLineLifecycleServiceGrpc.BudgetLineLifecycleServiceBlockingStub stub;

        BudgetLineLifecycleDestination(ChannelRegistry channels) {
            this.stub = BudgetLineLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.BudgetLineLifecycleService"));
        }

        @Override
        public void send(Row snapshot) {
            stub.activateBudgetLine(ActivateBudgetLineRequest.newBuilder()
                    .setDetails(ActivateBudgetLineRequest.Details.newBuilder().setReasonCode(snapshot.message()))
                    .build());
        }
    }

    /** Hands snapshots to acme.compliance.v1.SanctionCalculationService. */
    static final class SanctionCalculationDestination implements Destination {
        private final SanctionCalculationServiceGrpc.SanctionCalculationServiceBlockingStub stub;

        SanctionCalculationDestination(ChannelRegistry channels) {
            this.stub = SanctionCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.compliance.v1.SanctionCalculationService"));
        }

        @Override
        public void send(Row snapshot) {
            stub.explainSanctionCalculation(ExplainSanctionCalculationRequest.newBuilder()
                    .setDetails(ExplainSanctionCalculationRequest.Details.newBuilder().setLocale(snapshot.message()))
                    .setSanction(Sanction.newBuilder().setSanctionId(snapshot.correlationId()))
                    .setSanctionId(snapshot.status())
                    .build());
        }
    }

    /** Writes snapshots to acme.treasury.v1.FxHedgeReportingService. */
    static final class FxHedgeReportingDestination implements Destination {
        private final FxHedgeReportingServiceGrpc.FxHedgeReportingServiceBlockingStub stub;

        FxHedgeReportingDestination(ChannelRegistry channels) {
            this.stub = FxHedgeReportingServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.FxHedgeReportingService"));
        }

        @Override
        public void send(Row snapshot) {
            stub.fetchFxHedgeReport(FetchFxHedgeReportRequest.newBuilder()
                    .setFxHedgeId(snapshot.referenceId())
                    .build());
        }
    }

    /** Hands snapshots to acme.assets.v1.DisposalLifecycleService. */
    static final class DisposalLifecycleDestination implements Destination {
        private final DisposalLifecycleServiceGrpc.DisposalLifecycleServiceBlockingStub stub;

        DisposalLifecycleDestination(ChannelRegistry channels) {
            this.stub = DisposalLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.assets.v1.DisposalLifecycleService"));
        }

        @Override
        public void send(Row snapshot) {
            stub.terminateDisposal(TerminateDisposalRequest.newBuilder()
                    .setDetails(TerminateDisposalRequest.Details.newBuilder().setReasonCode(snapshot.referenceId()))
                    .setReason(snapshot.correlationId())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = CreditNoteApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.CreditNoteApprovalService"));
        var reply = reader.rejectCreditNote(RejectCreditNoteRequest.newBuilder().setReason("main-sync-credit-note-id").build());
        Row snapshot = new Row(
                reply.getOutcome().getReferenceId(),
                reply.getResult().getCorrelationId(),
                reply.getResult().getMessage(),
                Text.normalize(reply.getResult().getStatus()));
        routeSyncCreditNoteId("budget-line-lifecycle", snapshot, Map.of(
                "budget-line-lifecycle", new BudgetLineLifecycleDestination(channels),
                "sanction-calculation", new SanctionCalculationDestination(channels),
                "fx-hedge-reporting", new FxHedgeReportingDestination(channels),
                "disposal-lifecycle", new DisposalLifecycleDestination(channels)));
    }

    /** Hands a snapshot to the destination registered for its kind. */
    static void routeSyncCreditNoteId(String kind, Row snapshot, Map<String, Destination> registry) {
        Destination destination = registry.get(kind);
        if (destination == null) {
            throw new IllegalStateException("nothing registered for " + kind);
        }
        destination.send(snapshot);
    }
}
