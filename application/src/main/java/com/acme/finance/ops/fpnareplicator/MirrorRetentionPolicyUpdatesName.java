package com.acme.finance.ops.fpnareplicator;

import com.acme.audit.v1.RetentionPolicyNotificationServiceGrpc;
import com.acme.audit.v1.SubscribeRetentionPolicyUpdatesRequest;
import com.acme.authorization.v1.AccessPolicy;
import com.acme.authorization.v1.AccessPolicyValidationServiceGrpc;
import com.acme.authorization.v1.ValidateAccessPolicyRequest;
import com.acme.billing.v1.BillingAccountApprovalServiceGrpc;
import com.acme.billing.v1.RejectBillingAccountRequest;
import com.acme.common.v1.PageRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.search.v1.SearchIndexServiceGrpc;
import com.acme.search.v1.SearchSearchIndexesRequest;

/** Reads acme.audit.v1.RetentionPolicyNotificationService/SubscribeRetentionPolicyUpdates and hands what it keeps to the writer of its kind. */
final class MirrorRetentionPolicyUpdatesName {
    private MirrorRetentionPolicyUpdatesName() {}

    /** What the job keeps of each SubscribeRetentionPolicyUpdates response. */
    record Snapshot(String name, String retentionPolicyId) {}

    /** Where the job hands each row. */
    interface Writer {
        void write(Snapshot row);
    }

    /** Writes rows to acme.search.v1.SearchIndexService. */
    static final class SearchIndexWriter implements Writer {
        private final SearchIndexServiceGrpc.SearchIndexServiceBlockingStub stub;

        SearchIndexWriter(ChannelRegistry channels) {
            this.stub = SearchIndexServiceGrpc.newBlockingStub(channels.lookup("acme.search.v1.SearchIndexService"));
        }

        @Override
        public void write(Snapshot row) {
            stub.searchSearchIndexes(SearchSearchIndexesRequest.newBuilder()
                    .setFilter(SearchSearchIndexesRequest.Filter.newBuilder().setOwnerId(row.retentionPolicyId()))
                    .setPage(PageRequest.newBuilder().setPageToken(row.name()))
                    .build());
        }
    }

    /** Passes rows to acme.billing.v1.BillingAccountApprovalService. */
    static final class BillingAccountApprovalWriter implements Writer {
        private final BillingAccountApprovalServiceGrpc.BillingAccountApprovalServiceBlockingStub stub;

        BillingAccountApprovalWriter(ChannelRegistry channels) {
            this.stub = BillingAccountApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.BillingAccountApprovalService"));
        }

        @Override
        public void write(Snapshot row) {
            stub.rejectBillingAccount(RejectBillingAccountRequest.newBuilder()
                    .setDetails(RejectBillingAccountRequest.Details.newBuilder().setComment(row.name()))
                    .build());
        }
    }

    /** Hands rows to acme.authorization.v1.AccessPolicyValidationService. */
    static final class AccessPolicyValidationWriter implements Writer {
        private final AccessPolicyValidationServiceGrpc.AccessPolicyValidationServiceBlockingStub stub;

        AccessPolicyValidationWriter(ChannelRegistry channels) {
            this.stub = AccessPolicyValidationServiceGrpc.newBlockingStub(channels.lookup("acme.authorization.v1.AccessPolicyValidationService"));
        }

        @Override
        public void write(Snapshot row) {
            stub.validateAccessPolicy(ValidateAccessPolicyRequest.newBuilder()
                    .setReason(row.retentionPolicyId())
                    .setAccessPolicy(AccessPolicy.newBuilder().setDescription(row.name()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = RetentionPolicyNotificationServiceGrpc.newBlockingStub(channels.lookup("acme.audit.v1.RetentionPolicyNotificationService"));
        var found = origin.subscribeRetentionPolicyUpdates(SubscribeRetentionPolicyUpdatesRequest.newBuilder().setReason("main-mirror-retention-policy-updates-name").build());
        Snapshot row = new Snapshot(
                found.getRetentionPolicy().getName(),
                found.getRetentionPolicy().getRetentionPolicyId());
        Writer[] chain = {
            new SearchIndexWriter(channels),
            new BillingAccountApprovalWriter(channels),
            new AccessPolicyValidationWriter(channels)
        };
        chain[0].write(row);
    }
}
