package com.acme.finance.ops.fpnareplicator;

import com.acme.compliance.v1.AdvanceComplianceCaseWorkflowRequest;
import com.acme.compliance.v1.ComplianceCaseWorkflowServiceGrpc;
import com.acme.expenses.v1.ExpensePolicySyncServiceGrpc;
import com.acme.expenses.v1.SyncExpensePoliciesRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.helpdesk.v1.QuoteTicketRequest;
import com.acme.helpdesk.v1.Ticket;
import com.acme.helpdesk.v1.TicketCalculationServiceGrpc;
import com.acme.treasury.v1.FxHedgeApprovalServiceGrpc;
import com.acme.treasury.v1.SubmitFxHedgeRequest;

/** Reads acme.treasury.v1.FxHedgeApprovalService/SubmitFxHedge and hands what it keeps to the target of its kind. */
final class ForwardFxHedgeMessage {
    private ForwardFxHedgeMessage() {}

    /** What the job keeps of each SubmitFxHedge response. */
    record Snapshot(String message, String status) {}

    /** Hands each entry on, after noting it. */
    abstract static class Target {
        final void send(Snapshot entry) {
            System.out.println("handing off " + entry.message());
            perform(entry);
        }

        protected abstract void perform(Snapshot entry);
    }

    /** Writes entries to acme.helpdesk.v1.TicketCalculationService. */
    static final class TicketCalculationTarget extends Target {
        private final TicketCalculationServiceGrpc.TicketCalculationServiceBlockingStub stub;

        TicketCalculationTarget(ChannelRegistry channels) {
            this.stub = TicketCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.helpdesk.v1.TicketCalculationService"));
        }

        @Override
        protected void perform(Snapshot entry) {
            stub.quoteTicket(QuoteTicketRequest.newBuilder()
                    .setTicket(Ticket.newBuilder().setSubject(entry.status()))
                    .build());
        }
    }

    /** Writes entries to acme.compliance.v1.ComplianceCaseWorkflowService. */
    static final class ComplianceCaseWorkflowTarget extends Target {
        private final ComplianceCaseWorkflowServiceGrpc.ComplianceCaseWorkflowServiceBlockingStub stub;

        ComplianceCaseWorkflowTarget(ChannelRegistry channels) {
            this.stub = ComplianceCaseWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.compliance.v1.ComplianceCaseWorkflowService"));
        }

        @Override
        protected void perform(Snapshot entry) {
            stub.advanceComplianceCaseWorkflow(AdvanceComplianceCaseWorkflowRequest.newBuilder()
                    .setDetails(AdvanceComplianceCaseWorkflowRequest.Details.newBuilder().setStep(entry.message()))
                    .build());
        }
    }

    /** Writes entries to acme.expenses.v1.ExpensePolicySyncService. */
    static final class ExpensePolicySyncTarget extends Target {
        private final ExpensePolicySyncServiceGrpc.ExpensePolicySyncServiceBlockingStub stub;

        ExpensePolicySyncTarget(ChannelRegistry channels) {
            this.stub = ExpensePolicySyncServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.ExpensePolicySyncService"));
        }

        @Override
        protected void perform(Snapshot entry) {
            stub.syncExpensePolicies(SyncExpensePoliciesRequest.newBuilder()
                    .setDetails(SyncExpensePoliciesRequest.Details.newBuilder().setResolution(entry.status()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = FxHedgeApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.FxHedgeApprovalService"));
        var got = origin.submitFxHedge(SubmitFxHedgeRequest.newBuilder().setReason("nightly-forward-fx-hedge-message").build());
        Snapshot entry = new Snapshot(got.getResult().getMessage(), got.getResult().getStatus());
        Target target = new ExpensePolicySyncTarget(channels);
        target.send(entry);
    }
}
