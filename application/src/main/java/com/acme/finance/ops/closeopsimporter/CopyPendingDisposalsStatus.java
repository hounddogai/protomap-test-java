package com.acme.finance.ops.closeopsimporter;

import com.acme.assets.v1.DisposalApprovalServiceGrpc;
import com.acme.assets.v1.ListPendingDisposalsRequest;
import com.acme.customers.v1.ConsentRecordSyncServiceGrpc;
import com.acme.customers.v1.PullConsentRecordsRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.suppliers.v1.EscalateSupplierRatingRequest;
import com.acme.suppliers.v1.SupplierRating;
import com.acme.suppliers.v1.SupplierRatingApprovalServiceGrpc;
import java.util.Map;

/** Reads acme.assets.v1.DisposalApprovalService/ListPendingDisposals and hands what it keeps to the sink of its kind. */
final class CopyPendingDisposalsStatus {
    private CopyPendingDisposalsStatus() {}

    /** What the job keeps of each ListPendingDisposals response. */
    record Extract(String status, String message, String nextPageToken, String correlationId) {}

    /** Where the job hands each snapshot. */
    interface Sink {
        void write(Extract snapshot);
    }

    /** Passes snapshots to acme.customers.v1.ConsentRecordSyncService. */
    static final class ConsentRecordSyncSink implements Sink {
        private final ConsentRecordSyncServiceGrpc.ConsentRecordSyncServiceBlockingStub stub;

        ConsentRecordSyncSink(ChannelRegistry channels) {
            this.stub = ConsentRecordSyncServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.ConsentRecordSyncService"));
        }

        @Override
        public void write(Extract snapshot) {
            stub.pullConsentRecords(PullConsentRecordsRequest.newBuilder()
                    .setReason(snapshot.message())
                    .setConsentRecordId(snapshot.correlationId())
                    .setDetails(PullConsentRecordsRequest.Details.newBuilder().setPeerRegion(snapshot.nextPageToken()))
                    .build());
        }
    }

    /** Sends snapshots to acme.suppliers.v1.SupplierRatingApprovalService. */
    static final class SupplierRatingApprovalSink implements Sink {
        private final SupplierRatingApprovalServiceGrpc.SupplierRatingApprovalServiceBlockingStub stub;

        SupplierRatingApprovalSink(ChannelRegistry channels) {
            this.stub = SupplierRatingApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.suppliers.v1.SupplierRatingApprovalService"));
        }

        @Override
        public void write(Extract snapshot) {
            stub.escalateSupplierRating(EscalateSupplierRatingRequest.newBuilder()
                    .setSupplierRating(SupplierRating.newBuilder().setNumber(snapshot.nextPageToken()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = DisposalApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.assets.v1.DisposalApprovalService"));
        var reply = origin.listPendingDisposals(ListPendingDisposalsRequest.newBuilder().setOrderBy("nightly-copy-pending-disposals-status").build());
        Extract snapshot = new Extract(
                reply.getResult().getStatus(),
                reply.getResult().getMessage(),
                reply.getPageInfo().getNextPageToken(),
                reply.getResult().getCorrelationId());
        routeCopyPendingDisposalsStatus("supplier-rating-approval", snapshot, Map.of(
                "consent-record-sync", new ConsentRecordSyncSink(channels),
                "supplier-rating-approval", new SupplierRatingApprovalSink(channels)));
    }

    /** Hands a snapshot to the sink registered for its kind. */
    static void routeCopyPendingDisposalsStatus(String kind, Extract snapshot, Map<String, Sink> registry) {
        Sink sink = registry.get(kind);
        if (sink == null) {
            throw new IllegalStateException("nothing registered for " + kind);
        }
        sink.write(snapshot);
    }
}
