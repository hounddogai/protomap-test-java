package com.acme.finance.ops.spendctlbackfill;

import com.acme.common.v1.PageRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.insurance.v1.ApproveClaimRequest;
import com.acme.insurance.v1.ClaimApprovalServiceGrpc;
import com.acme.ledger.v1.JournalEntryNotificationServiceGrpc;
import com.acme.ledger.v1.ListJournalEntrySubscriptionsRequest;

/** Reads acme.insurance.v1.ClaimApprovalService/ApproveClaim and hands what it keeps to acme.ledger.v1.JournalEntryNotificationService. */
final class CopyClaimStatus {
    private CopyClaimStatus() {}

    /** What the job keeps of each ApproveClaim response. */
    record Fields(String status, String subject, String referenceId, String claimId) {}

    /** Hands entries to acme.ledger.v1.JournalEntryNotificationService. */
    static final class JournalEntryNotificationDestination {
        private final JournalEntryNotificationServiceGrpc.JournalEntryNotificationServiceBlockingStub stub;

        JournalEntryNotificationDestination(ChannelRegistry channels) {
            this.stub = JournalEntryNotificationServiceGrpc.newBlockingStub(channels.lookup("acme.ledger.v1.JournalEntryNotificationService"));
        }

        void send(Fields entry) {
            stub.listJournalEntrySubscriptions(ListJournalEntrySubscriptionsRequest.newBuilder()
                    .setFilter(ListJournalEntrySubscriptionsRequest.Filter.newBuilder().setRegion(entry.claimId()).setQuery(entry.referenceId()))
                    .setPage(PageRequest.newBuilder().setPageToken(entry.subject()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = ClaimApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.ClaimApprovalService"));
        var reply = source.approveClaim(ApproveClaimRequest.newBuilder().setReason("default-copy-claim-status").build());
        Fields entry = new Fields(
                reply.getOutcome().getStatus(),
                reply.getClaim().getSubject(),
                reply.getOutcome().getReferenceId(),
                reply.getClaim().getClaimId());
        new JournalEntryNotificationDestination(channels).send(entry);
    }
}
