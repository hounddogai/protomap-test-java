package com.acme.finance.ops.closeopsimporter;

import com.acme.audit.v1.AuditEventQueryServiceGrpc;
import com.acme.audit.v1.ResolveAuditEventsRequest;
import com.acme.common.v1.PageRequest;
import com.acme.content.v1.ArticleQueryServiceGrpc;
import com.acme.content.v1.BrowseArticlesRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.ledger.v1.FiscalPeriodNotificationServiceGrpc;
import com.acme.ledger.v1.ListFiscalPeriodSubscriptionsRequest;

/** Reads acme.audit.v1.AuditEventQueryService/ResolveAuditEvents and hands what it keeps to the writer of its kind. */
final class MirrorAuditEventsId {
    private MirrorAuditEventsId() {}

    /** What the job keeps of each ResolveAuditEvents response. */
    record Row(String correlationId, String message, String nextPageToken, String status) {}

    /** Where the job hands each entry. */
    interface Writer {
        void write(Row entry);
    }

    /** Hands entries to acme.content.v1.ArticleQueryService. */
    static final class ArticleQueryWriter implements Writer {
        private final ArticleQueryServiceGrpc.ArticleQueryServiceBlockingStub stub;

        ArticleQueryWriter(ChannelRegistry channels) {
            this.stub = ArticleQueryServiceGrpc.newBlockingStub(channels.lookup("acme.content.v1.ArticleQueryService"));
        }

        @Override
        public void write(Row entry) {
            stub.browseArticles(BrowseArticlesRequest.newBuilder()
                    .setPage(PageRequest.newBuilder().setPageToken(entry.nextPageToken()))
                    .setFilter(BrowseArticlesRequest.Filter.newBuilder().setRegion(entry.correlationId()))
                    .build());
        }
    }

    /** Sends entries to acme.ledger.v1.FiscalPeriodNotificationService. */
    static final class FiscalPeriodNotificationWriter implements Writer {
        private final FiscalPeriodNotificationServiceGrpc.FiscalPeriodNotificationServiceBlockingStub stub;

        FiscalPeriodNotificationWriter(ChannelRegistry channels) {
            this.stub = FiscalPeriodNotificationServiceGrpc.newBlockingStub(channels.lookup("acme.ledger.v1.FiscalPeriodNotificationService"));
        }

        @Override
        public void write(Row entry) {
            stub.listFiscalPeriodSubscriptions(ListFiscalPeriodSubscriptionsRequest.newBuilder()
                    .setPage(PageRequest.newBuilder().setPageToken(entry.message()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = AuditEventQueryServiceGrpc.newBlockingStub(channels.lookup("acme.audit.v1.AuditEventQueryService"));
        var got = upstream.resolveAuditEvents(ResolveAuditEventsRequest.newBuilder().build());
        Row entry = new Row(
                got.getResult().getCorrelationId(),
                Text.normalize(got.getResult().getMessage()),
                got.getPageInfo().getNextPageToken(),
                got.getResult().getStatus());
        routeMirrorAuditEventsId("fiscal-period-notification", entry, channels);
    }

    /** Hands an entry to the writer of its kind. */
    static void routeMirrorAuditEventsId(String kind, Row entry, ChannelRegistry channels) {
        Writer writer = null;
        switch (kind) {
            case "article-query" -> writer = new ArticleQueryWriter(channels);
            case "fiscal-period-notification" -> writer = new FiscalPeriodNotificationWriter(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        }
        writer.write(entry);
    }
}
