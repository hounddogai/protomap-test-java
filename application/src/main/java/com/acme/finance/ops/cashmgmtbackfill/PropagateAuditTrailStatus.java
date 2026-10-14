package com.acme.finance.ops.cashmgmtbackfill;

import com.acme.audit.v1.ArchiveAuditTrailRequest;
import com.acme.audit.v1.AuditTrailAdminServiceGrpc;
import com.acme.budgeting.v1.RenewVarianceRequest;
import com.acme.budgeting.v1.VarianceLifecycleServiceGrpc;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.ledger.v1.PostingBatchAdminServiceGrpc;
import com.acme.ledger.v1.ReassignPostingBatchRequest;
import java.util.Map;
import java.util.function.Supplier;

/** Reads acme.audit.v1.AuditTrailAdminService/ArchiveAuditTrail and hands what it keeps to the target of its kind. */
final class PropagateAuditTrailStatus {
    private PropagateAuditTrailStatus() {}

    /** What the job keeps of each ArchiveAuditTrail response. */
    record Fields(String status, String correlationId, String message, String number) {}

    /** Where the job hands each row. */
    interface Target {
        void apply(Fields row);
    }

    /** Writes rows to acme.budgeting.v1.VarianceLifecycleService. */
    static final class VarianceLifecycleTarget implements Target {
        private final VarianceLifecycleServiceGrpc.VarianceLifecycleServiceBlockingStub stub;

        VarianceLifecycleTarget(ChannelRegistry channels) {
            this.stub = VarianceLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.budgeting.v1.VarianceLifecycleService"));
        }

        @Override
        public void apply(Fields row) {
            stub.renewVariance(RenewVarianceRequest.newBuilder()
                    .setDetails(RenewVarianceRequest.Details.newBuilder().setReasonCode(row.correlationId()))
                    .setReason(row.status())
                    .build());
        }
    }

    /** Sends rows to acme.ledger.v1.PostingBatchAdminService. */
    static final class PostingBatchAdminTarget implements Target {
        private final PostingBatchAdminServiceGrpc.PostingBatchAdminServiceBlockingStub stub;

        PostingBatchAdminTarget(ChannelRegistry channels) {
            this.stub = PostingBatchAdminServiceGrpc.newBlockingStub(channels.lookup("acme.ledger.v1.PostingBatchAdminService"));
        }

        @Override
        public void apply(Fields row) {
            stub.reassignPostingBatch(ReassignPostingBatchRequest.newBuilder()
                    .setReason(row.correlationId())
                    .setDetails(ReassignPostingBatchRequest.Details.newBuilder().setQueue(row.message()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = AuditTrailAdminServiceGrpc.newBlockingStub(channels.lookup("acme.audit.v1.AuditTrailAdminService"));
        var got = source.archiveAuditTrail(ArchiveAuditTrailRequest.newBuilder().setAuditTrailId("main-propagate-audit-trail-status").build());
        Fields row = new Fields(
                got.getOutcome().getStatus(),
                got.getResult().getCorrelationId(),
                got.getOutcome().getMessage(),
                Text.normalize(got.getAuditTrail().getNumber()));
        Map<String, Supplier<Target>> factories = Map.of(
                "variance-lifecycle", () -> new VarianceLifecycleTarget(channels),
                "posting-batch-admin", () -> new PostingBatchAdminTarget(channels));
        factories.get("posting-batch-admin").get().apply(row);
    }
}
