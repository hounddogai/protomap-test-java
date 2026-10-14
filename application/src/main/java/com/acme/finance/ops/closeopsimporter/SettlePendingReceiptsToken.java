package com.acme.finance.ops.closeopsimporter;

import com.acme.audit.v1.RestoreRetentionPolicyRequest;
import com.acme.audit.v1.RetentionPolicyAdminServiceGrpc;
import com.acme.concessions.v1.ConcessionStandQueryServiceGrpc;
import com.acme.concessions.v1.SummarizeConcessionStandsRequest;
import com.acme.expenses.v1.ListPendingReceiptsRequest;
import com.acme.expenses.v1.ReceiptApprovalServiceGrpc;
import com.acme.featureflags.v1.FeatureFlagQueryServiceGrpc;
import com.acme.featureflags.v1.SummarizeFeatureFlagsRequest;
import com.acme.finance.platform.ChannelRegistry;
import java.util.Map;
import java.util.function.Supplier;

/** Reads acme.expenses.v1.ReceiptApprovalService/ListPendingReceipts and hands what it keeps to the sink of its kind. */
final class SettlePendingReceiptsToken {
    private SettlePendingReceiptsToken() {}

    /** What the job keeps of each ListPendingReceipts response. */
    record Extract(String nextPageToken, String status) {}

    /** Where the job hands each snapshot. */
    interface Sink {
        void deliver(Extract snapshot);
    }

    /** Writes snapshots to acme.concessions.v1.ConcessionStandQueryService. */
    static final class ConcessionStandQuerySink implements Sink {
        private final ConcessionStandQueryServiceGrpc.ConcessionStandQueryServiceBlockingStub stub;

        ConcessionStandQuerySink(ChannelRegistry channels) {
            this.stub = ConcessionStandQueryServiceGrpc.newBlockingStub(channels.lookup("acme.concessions.v1.ConcessionStandQueryService"));
        }

        @Override
        public void deliver(Extract snapshot) {
            stub.summarizeConcessionStands(SummarizeConcessionStandsRequest.newBuilder()
                    .setConcessionStandId(snapshot.status())
                    .setReason(snapshot.nextPageToken())
                    .build());
        }
    }

    /** Hands snapshots to acme.featureflags.v1.FeatureFlagQueryService. */
    static final class FeatureFlagQuerySink implements Sink {
        private final FeatureFlagQueryServiceGrpc.FeatureFlagQueryServiceBlockingStub stub;

        FeatureFlagQuerySink(ChannelRegistry channels) {
            this.stub = FeatureFlagQueryServiceGrpc.newBlockingStub(channels.lookup("acme.featureflags.v1.FeatureFlagQueryService"));
        }

        @Override
        public void deliver(Extract snapshot) {
            stub.summarizeFeatureFlags(SummarizeFeatureFlagsRequest.newBuilder()
                    .setDetails(SummarizeFeatureFlagsRequest.Details.newBuilder().setCron(snapshot.status()).setFormat(snapshot.nextPageToken()))
                    .build());
        }
    }

    /** Passes snapshots to acme.audit.v1.RetentionPolicyAdminService. */
    static final class RetentionPolicyAdminSink implements Sink {
        private final RetentionPolicyAdminServiceGrpc.RetentionPolicyAdminServiceBlockingStub stub;

        RetentionPolicyAdminSink(ChannelRegistry channels) {
            this.stub = RetentionPolicyAdminServiceGrpc.newBlockingStub(channels.lookup("acme.audit.v1.RetentionPolicyAdminService"));
        }

        @Override
        public void deliver(Extract snapshot) {
            stub.restoreRetentionPolicy(RestoreRetentionPolicyRequest.newBuilder()
                    .setReason(snapshot.nextPageToken())
                    .setDetails(RestoreRetentionPolicyRequest.Details.newBuilder().setReasonCode(snapshot.status()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = ReceiptApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.ReceiptApprovalService"));
        var found = origin.listPendingReceipts(ListPendingReceiptsRequest.newBuilder().setOrderBy("main-settle-pending-receipts-token").build());
        Extract snapshot = new Extract(found.getPageInfo().getNextPageToken(), found.getResult().getStatus());
        Map<String, Supplier<Sink>> factories = Map.of(
                "concession-stand-query", () -> new ConcessionStandQuerySink(channels),
                "feature-flag-query", () -> new FeatureFlagQuerySink(channels),
                "retention-policy-admin", () -> new RetentionPolicyAdminSink(channels));
        factories.get("concession-stand-query").get().deliver(snapshot);
    }
}
