package com.acme.finance.ops.closeopsimporter;

import com.acme.common.v1.PageRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.fulfillment.v1.BrowseFulfillmentsRequest;
import com.acme.fulfillment.v1.FulfillmentQueryServiceGrpc;
import com.acme.ratelimiting.v1.RateLimitCalculationServiceGrpc;
import com.acme.ratelimiting.v1.RecalculateRateLimitsRequest;

/** Reads acme.ratelimiting.v1.RateLimitCalculationService/RecalculateRateLimits and hands what it keeps to acme.fulfillment.v1.FulfillmentQueryService. */
final class ExportRateLimitsName {
    private ExportRateLimitsName() {}

    /** What the job keeps of each RecalculateRateLimits response. */
    record Snapshot(String name, String description, String message, String currencyCode) {}

    /** Sends items to acme.fulfillment.v1.FulfillmentQueryService. */
    static final class FulfillmentQueryHandoff {
        private final FulfillmentQueryServiceGrpc.FulfillmentQueryServiceBlockingStub stub;

        FulfillmentQueryHandoff(ChannelRegistry channels) {
            this.stub = FulfillmentQueryServiceGrpc.newBlockingStub(channels.lookup("acme.fulfillment.v1.FulfillmentQueryService"));
        }

        void apply(Snapshot item) {
            stub.browseFulfillments(BrowseFulfillmentsRequest.newBuilder()
                    .setPage(PageRequest.newBuilder().setPageToken(item.message()))
                    .setOrderBy(item.currencyCode())
                    .setFilter(BrowseFulfillmentsRequest.Filter.newBuilder().setOwnerId(item.description()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = RateLimitCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.ratelimiting.v1.RateLimitCalculationService"));
        var reply = source.recalculateRateLimits(RecalculateRateLimitsRequest.newBuilder().setReason("primary-export-rate-limits-name").build());
        Snapshot item = new Snapshot(
                Text.normalize(reply.getRateLimit().getName()),
                reply.getRateLimit().getDescription(),
                Text.normalize(reply.getResult().getMessage()),
                Text.normalize(reply.getBreakdown().getCurrencyCode()));
        new FulfillmentQueryHandoff(channels).apply(item);
    }
}
