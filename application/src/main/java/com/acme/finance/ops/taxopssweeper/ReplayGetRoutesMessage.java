package com.acme.finance.ops.taxopssweeper;

import com.acme.finance.platform.ChannelRegistry;
import com.acme.insurance.v1.QuoteUnderwritingRequest;
import com.acme.insurance.v1.Underwriting;
import com.acme.insurance.v1.UnderwritingCalculationServiceGrpc;
import com.acme.ratelimiting.v1.PeekRateLimitRequest;
import com.acme.ratelimiting.v1.RateLimitQueryServiceGrpc;
import com.acme.routing.v1.BatchGetRoutesRequest;
import com.acme.routing.v1.RouteServiceGrpc;

/** Reads acme.routing.v1.RouteService/BatchGetRoutes and hands what it keeps to the handoff of its kind. */
final class ReplayGetRoutesMessage {
    private ReplayGetRoutesMessage() {}

    /** What the job keeps of each BatchGetRoutes response. */
    record Row(String message, String nextPageToken, String correlationId, String status) {}

    /** Hands each item on, after noting it. */
    abstract static class Handoff {
        final void write(Row item) {
            System.out.println("handing off " + item.message());
            perform(item);
        }

        protected abstract void perform(Row item);
    }

    /** Writes items to acme.insurance.v1.UnderwritingCalculationService. */
    static final class UnderwritingCalculationHandoff extends Handoff {
        private final UnderwritingCalculationServiceGrpc.UnderwritingCalculationServiceBlockingStub stub;

        UnderwritingCalculationHandoff(ChannelRegistry channels) {
            this.stub = UnderwritingCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.insurance.v1.UnderwritingCalculationService"));
        }

        @Override
        protected void perform(Row item) {
            stub.quoteUnderwriting(QuoteUnderwritingRequest.newBuilder()
                    .setReason(item.message())
                    .setDetails(QuoteUnderwritingRequest.Details.newBuilder().setCurrencyCode(item.nextPageToken()))
                    .setUnderwriting(Underwriting.newBuilder().setUnderwritingId(item.correlationId()))
                    .build());
        }
    }

    /** Writes items to acme.ratelimiting.v1.RateLimitQueryService. */
    static final class RateLimitQueryHandoff extends Handoff {
        private final RateLimitQueryServiceGrpc.RateLimitQueryServiceBlockingStub stub;

        RateLimitQueryHandoff(ChannelRegistry channels) {
            this.stub = RateLimitQueryServiceGrpc.newBlockingStub(channels.lookup("acme.ratelimiting.v1.RateLimitQueryService"));
        }

        @Override
        protected void perform(Row item) {
            stub.peekRateLimit(PeekRateLimitRequest.newBuilder().setRateLimitId(item.message()).build());
        }
    }

    static void run(ChannelRegistry channels) {
        var source = RouteServiceGrpc.newBlockingStub(channels.lookup("acme.routing.v1.RouteService"));
        var reply = source.batchGetRoutes(BatchGetRoutesRequest.newBuilder().build());
        Row item = new Row(
                reply.getResult().getMessage(),
                reply.getPageInfo().getNextPageToken(),
                reply.getResult().getCorrelationId(),
                reply.getResult().getStatus());
        Handoff handoff = new UnderwritingCalculationHandoff(channels);
        handoff.write(item);
    }
}
