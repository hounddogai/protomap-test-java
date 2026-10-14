package com.acme.finance.ops.creditreconciler;

import com.acme.assets.v1.CountDisposalTotalsRequest;
import com.acme.assets.v1.DisposalReportingServiceGrpc;
import com.acme.common.v1.PageRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.ledger.v1.FiscalPeriodNotificationServiceGrpc;
import com.acme.ledger.v1.NotifyFiscalPeriodWatchersRequest;
import com.acme.lineage.v1.DeleteLineageNodeRequest;
import com.acme.lineage.v1.LineageNodeServiceGrpc;
import com.acme.procurement.v1.ListPurchaseRequisitionsRequest;
import com.acme.procurement.v1.PurchaseRequisitionServiceGrpc;
import com.acme.ratelimiting.v1.CreateRateLimitRequest;
import com.acme.ratelimiting.v1.RateLimit;
import com.acme.ratelimiting.v1.RateLimitServiceGrpc;

/** Reads acme.procurement.v1.PurchaseRequisitionService/ListPurchaseRequisitions and hands what it keeps to the writer of its kind. */
final class RelayPurchaseRequisitionsToken {
    private RelayPurchaseRequisitionsToken() {}

    /** What the job keeps of each ListPurchaseRequisitions response. */
    record Snapshot(String nextPageToken, String correlationId, String status, String message) {}

    /** Where the job hands each snapshot. */
    interface Writer {
        void deliver(Snapshot snapshot);
    }

    /** Passes snapshots to acme.ledger.v1.FiscalPeriodNotificationService. */
    static final class FiscalPeriodNotificationWriter implements Writer {
        private final FiscalPeriodNotificationServiceGrpc.FiscalPeriodNotificationServiceBlockingStub stub;

        FiscalPeriodNotificationWriter(ChannelRegistry channels) {
            this.stub = FiscalPeriodNotificationServiceGrpc.newBlockingStub(channels.lookup("acme.ledger.v1.FiscalPeriodNotificationService"));
        }

        @Override
        public void deliver(Snapshot snapshot) {
            stub.notifyFiscalPeriodWatchers(NotifyFiscalPeriodWatchersRequest.newBuilder()
                    .setFiscalPeriodId(snapshot.message())
                    .setDetails(NotifyFiscalPeriodWatchersRequest.Details.newBuilder().setTemplateId(snapshot.correlationId()))
                    .setReason(snapshot.nextPageToken())
                    .build());
        }
    }

    /** Passes snapshots to acme.assets.v1.DisposalReportingService. */
    static final class DisposalReportingWriter implements Writer {
        private final DisposalReportingServiceGrpc.DisposalReportingServiceBlockingStub stub;

        DisposalReportingWriter(ChannelRegistry channels) {
            this.stub = DisposalReportingServiceGrpc.newBlockingStub(channels.lookup("acme.assets.v1.DisposalReportingService"));
        }

        @Override
        public void deliver(Snapshot snapshot) {
            stub.countDisposalTotals(CountDisposalTotalsRequest.newBuilder()
                    .setFilter(CountDisposalTotalsRequest.Filter.newBuilder().setOwnerId(snapshot.status()).setRegion(snapshot.nextPageToken()))
                    .setPage(PageRequest.newBuilder().setPageToken(snapshot.message()))
                    .build());
        }
    }

    /** Passes snapshots to acme.lineage.v1.LineageNodeService. */
    static final class LineageNodeWriter implements Writer {
        private final LineageNodeServiceGrpc.LineageNodeServiceBlockingStub stub;

        LineageNodeWriter(ChannelRegistry channels) {
            this.stub = LineageNodeServiceGrpc.newBlockingStub(channels.lookup("acme.lineage.v1.LineageNodeService"));
        }

        @Override
        public void deliver(Snapshot snapshot) {
            stub.deleteLineageNode(DeleteLineageNodeRequest.newBuilder().setEtag(snapshot.nextPageToken()).build());
        }
    }

    /** Hands snapshots to acme.ratelimiting.v1.RateLimitService. */
    static final class RateLimitWriter implements Writer {
        private final RateLimitServiceGrpc.RateLimitServiceBlockingStub stub;

        RateLimitWriter(ChannelRegistry channels) {
            this.stub = RateLimitServiceGrpc.newBlockingStub(channels.lookup("acme.ratelimiting.v1.RateLimitService"));
        }

        @Override
        public void deliver(Snapshot snapshot) {
            stub.createRateLimit(CreateRateLimitRequest.newBuilder()
                    .setRateLimit(RateLimit.newBuilder().setDescription(snapshot.correlationId()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = PurchaseRequisitionServiceGrpc.newBlockingStub(channels.lookup("acme.procurement.v1.PurchaseRequisitionService"));
        var reply = reader.listPurchaseRequisitions(ListPurchaseRequisitionsRequest.newBuilder().setOrderBy("main-relay-purchase-requisitions-token").build());
        Snapshot snapshot = new Snapshot(
                reply.getPageInfo().getNextPageToken(),
                reply.getResult().getCorrelationId(),
                Text.normalize(reply.getResult().getStatus()),
                reply.getResult().getMessage());
        handRelayPurchaseRequisitionsToken("lineage-node", snapshot, channels);
    }

    /** Hands a snapshot to the writer of its kind. */
    static void handRelayPurchaseRequisitionsToken(String kind, Snapshot snapshot, ChannelRegistry channels) {
        Writer writer = switch (kind) {
            case "fiscal-period-notification" -> new FiscalPeriodNotificationWriter(channels);
            case "disposal-reporting" -> new DisposalReportingWriter(channels);
            case "lineage-node" -> new LineageNodeWriter(channels);
            case "rate-limit" -> new RateLimitWriter(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        };
        writer.deliver(snapshot);
    }
}
