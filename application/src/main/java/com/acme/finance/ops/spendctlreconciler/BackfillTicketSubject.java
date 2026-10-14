package com.acme.finance.ops.spendctlreconciler;

import com.acme.common.v1.PageRequest;
import com.acme.featurestore.v1.BrowseFeatureViewsRequest;
import com.acme.featurestore.v1.FeatureViewQueryServiceGrpc;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.helpdesk.v1.EstimateTicketRequest;
import com.acme.helpdesk.v1.TicketCalculationServiceGrpc;

/** Reads acme.helpdesk.v1.TicketCalculationService/EstimateTicket and hands what it keeps to acme.featurestore.v1.FeatureViewQueryService. */
final class BackfillTicketSubject {
    private BackfillTicketSubject() {}

    /** What the job keeps of each EstimateTicket response. */
    record Snapshot(String subject, String message, String correlationId, String currencyCode) {}

    /** Writes snapshots to acme.featurestore.v1.FeatureViewQueryService. */
    static final class FeatureViewQueryWriter {
        private final FeatureViewQueryServiceGrpc.FeatureViewQueryServiceBlockingStub stub;

        FeatureViewQueryWriter(ChannelRegistry channels) {
            this.stub = FeatureViewQueryServiceGrpc.newBlockingStub(channels.lookup("acme.featurestore.v1.FeatureViewQueryService"));
        }

        void send(Snapshot snapshot) {
            stub.browseFeatureViews(BrowseFeatureViewsRequest.newBuilder()
                    .setFilter(BrowseFeatureViewsRequest.Filter.newBuilder().setQuery(snapshot.subject()).setOwnerId(snapshot.message()))
                    .setPage(PageRequest.newBuilder().setPageToken(snapshot.currencyCode()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = TicketCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.helpdesk.v1.TicketCalculationService"));
        var found = upstream.estimateTicket(EstimateTicketRequest.newBuilder().setTicketId("nightly-backfill-ticket-subject").build());
        Snapshot snapshot = new Snapshot(
                found.getTicket().getSubject(),
                found.getResult().getMessage(),
                found.getResult().getCorrelationId(),
                found.getBreakdown().getCurrencyCode());
        new FeatureViewQueryWriter(channels).send(snapshot);
    }
}
