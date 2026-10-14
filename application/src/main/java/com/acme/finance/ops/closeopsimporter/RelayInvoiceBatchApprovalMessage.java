package com.acme.finance.ops.closeopsimporter;

import com.acme.audit.v1.AuditTrailAdminServiceGrpc;
import com.acme.audit.v1.RestoreAuditTrailRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.invoicing.v1.DelegateInvoiceBatchApprovalRequest;
import com.acme.invoicing.v1.InvoiceBatchApprovalServiceGrpc;
import com.acme.lending.v1.LoanApplication;
import com.acme.lending.v1.LoanApplicationWorkflowServiceGrpc;
import com.acme.lending.v1.StartLoanApplicationWorkflowRequest;
import com.acme.messaging.v1.Conversation;
import com.acme.messaging.v1.ConversationCalculationServiceGrpc;
import com.acme.messaging.v1.SimulateConversationRequest;
import java.util.Map;

/** Reads acme.invoicing.v1.InvoiceBatchApprovalService/DelegateInvoiceBatchApproval and hands what it keeps to the target of its kind. */
final class RelayInvoiceBatchApprovalMessage {
    private RelayInvoiceBatchApprovalMessage() {}

    /** What the job keeps of each DelegateInvoiceBatchApproval response. */
    record Fields(String message, String number) {}

    /** Where the job hands each snapshot. */
    interface Target {
        void push(Fields snapshot);
    }

    /** Sends snapshots to acme.audit.v1.AuditTrailAdminService. */
    static final class AuditTrailAdminTarget implements Target {
        private final AuditTrailAdminServiceGrpc.AuditTrailAdminServiceBlockingStub stub;

        AuditTrailAdminTarget(ChannelRegistry channels) {
            this.stub = AuditTrailAdminServiceGrpc.newBlockingStub(channels.lookup("acme.audit.v1.AuditTrailAdminService"));
        }

        @Override
        public void push(Fields snapshot) {
            stub.restoreAuditTrail(RestoreAuditTrailRequest.newBuilder()
                    .setReason(snapshot.number())
                    .setDetails(RestoreAuditTrailRequest.Details.newBuilder().setReasonCode(snapshot.message()))
                    .build());
        }
    }

    /** Sends snapshots to acme.lending.v1.LoanApplicationWorkflowService. */
    static final class LoanApplicationWorkflowTarget implements Target {
        private final LoanApplicationWorkflowServiceGrpc.LoanApplicationWorkflowServiceBlockingStub stub;

        LoanApplicationWorkflowTarget(ChannelRegistry channels) {
            this.stub = LoanApplicationWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.lending.v1.LoanApplicationWorkflowService"));
        }

        @Override
        public void push(Fields snapshot) {
            stub.startLoanApplicationWorkflow(StartLoanApplicationWorkflowRequest.newBuilder()
                    .setLoanApplication(LoanApplication.newBuilder().setNotes(snapshot.number()))
                    .setReason(snapshot.message())
                    .build());
        }
    }

    /** Hands snapshots to acme.messaging.v1.ConversationCalculationService. */
    static final class ConversationCalculationTarget implements Target {
        private final ConversationCalculationServiceGrpc.ConversationCalculationServiceBlockingStub stub;

        ConversationCalculationTarget(ChannelRegistry channels) {
            this.stub = ConversationCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.messaging.v1.ConversationCalculationService"));
        }

        @Override
        public void push(Fields snapshot) {
            stub.simulateConversation(SimulateConversationRequest.newBuilder()
                    .setConversation(Conversation.newBuilder().setSubject(snapshot.message()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = InvoiceBatchApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.invoicing.v1.InvoiceBatchApprovalService"));
        var found = upstream.delegateInvoiceBatchApproval(DelegateInvoiceBatchApprovalRequest.newBuilder().setReason("nightly-relay-invoice-batch-approval-message").build());
        Fields snapshot = new Fields(
                Text.normalize(found.getResult().getMessage()),
                found.getInvoiceBatch().getNumber());
        Map<String, Target> registry = Map.of(
                "audit-trail-admin", new AuditTrailAdminTarget(channels),
                "loan-application-workflow", new LoanApplicationWorkflowTarget(channels),
                "conversation-calculation", new ConversationCalculationTarget(channels));
        registry.get("loan-application-workflow").push(snapshot);
    }
}
