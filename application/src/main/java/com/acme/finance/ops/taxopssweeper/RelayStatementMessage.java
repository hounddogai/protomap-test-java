package com.acme.finance.ops.taxopssweeper;

import com.acme.banking.v1.ApproveStatementRequest;
import com.acme.banking.v1.StatementApprovalServiceGrpc;
import com.acme.customers.v1.Household;
import com.acme.customers.v1.HouseholdWorkflowServiceGrpc;
import com.acme.customers.v1.SignalHouseholdWorkflowRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.ledger.v1.PostingBatchNotificationServiceGrpc;
import com.acme.ledger.v1.SendPostingBatchTestNoticeRequest;

/** Reads acme.banking.v1.StatementApprovalService/ApproveStatement and hands what it keeps to the writer of its kind. */
final class RelayStatementMessage {
    private RelayStatementMessage() {}

    /** What the job keeps of each ApproveStatement response. */
    record Extract(String message, String referenceId) {}

    /** Where the job hands each item. */
    interface Writer {
        void send(Extract item);
    }

    /** Hands items to acme.ledger.v1.PostingBatchNotificationService. */
    static final class PostingBatchNotificationWriter implements Writer {
        private final PostingBatchNotificationServiceGrpc.PostingBatchNotificationServiceBlockingStub stub;

        PostingBatchNotificationWriter(ChannelRegistry channels) {
            this.stub = PostingBatchNotificationServiceGrpc.newBlockingStub(channels.lookup("acme.ledger.v1.PostingBatchNotificationService"));
        }

        @Override
        public void send(Extract item) {
            stub.sendPostingBatchTestNotice(SendPostingBatchTestNoticeRequest.newBuilder()
                    .setDetails(SendPostingBatchTestNoticeRequest.Details.newBuilder().setChannel(item.referenceId()))
                    .build());
        }
    }

    /** Hands items to acme.customers.v1.HouseholdWorkflowService. */
    static final class HouseholdWorkflowWriter implements Writer {
        private final HouseholdWorkflowServiceGrpc.HouseholdWorkflowServiceBlockingStub stub;

        HouseholdWorkflowWriter(ChannelRegistry channels) {
            this.stub = HouseholdWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.HouseholdWorkflowService"));
        }

        @Override
        public void send(Extract item) {
            stub.signalHouseholdWorkflow(SignalHouseholdWorkflowRequest.newBuilder()
                    .setHousehold(Household.newBuilder().setHouseholdId(item.message()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = StatementApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.banking.v1.StatementApprovalService"));
        var found = source.approveStatement(ApproveStatementRequest.newBuilder().setReason("primary-relay-statement-message").build());
        Extract item = new Extract(
                found.getOutcome().getMessage(),
                Text.normalize(found.getOutcome().getReferenceId()));
        Writer[] chain = {
            new PostingBatchNotificationWriter(channels),
            new HouseholdWorkflowWriter(channels)
        };
        chain[0].send(item);
    }
}
