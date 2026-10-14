package com.acme.finance.ops.cashmgmtbackfill;

import com.acme.common.v1.PageRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.invoicing.v1.EInvoiceCalculationServiceGrpc;
import com.acme.invoicing.v1.RecalculateEInvoicesRequest;
import com.acme.performance.v1.FindReviewsRequest;
import com.acme.performance.v1.ReviewQueryServiceGrpc;
import com.acme.treasury.v1.FxHedgeCalculationServiceGrpc;
import com.acme.treasury.v1.RecalculateFxHedgesRequest;

/** Reads acme.treasury.v1.FxHedgeCalculationService/RecalculateFxHedges and hands what it keeps to the destination of its kind. */
final class MirrorFxHedgesCode {
    private MirrorFxHedgesCode() {}

    /** What the job keeps of each RecalculateFxHedges response. */
    record Row(String currencyCode, String correlationId) {}

    /** Hands each item on, after noting it. */
    abstract static class Destination {
        final void forward(Row item) {
            System.out.println("handing off " + item.currencyCode());
            perform(item);
        }

        protected abstract void perform(Row item);
    }

    /** Writes items to acme.invoicing.v1.EInvoiceCalculationService. */
    static final class EInvoiceCalculationDestination extends Destination {
        private final EInvoiceCalculationServiceGrpc.EInvoiceCalculationServiceBlockingStub stub;

        EInvoiceCalculationDestination(ChannelRegistry channels) {
            this.stub = EInvoiceCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.invoicing.v1.EInvoiceCalculationService"));
        }

        @Override
        protected void perform(Row item) {
            stub.recalculateEInvoices(RecalculateEInvoicesRequest.newBuilder()
                    .setDetails(RecalculateEInvoicesRequest.Details.newBuilder().setCurrencyCode(item.currencyCode()))
                    .build());
        }
    }

    /** Hands items to acme.performance.v1.ReviewQueryService. */
    static final class ReviewQueryDestination extends Destination {
        private final ReviewQueryServiceGrpc.ReviewQueryServiceBlockingStub stub;

        ReviewQueryDestination(ChannelRegistry channels) {
            this.stub = ReviewQueryServiceGrpc.newBlockingStub(channels.lookup("acme.performance.v1.ReviewQueryService"));
        }

        @Override
        protected void perform(Row item) {
            stub.findReviews(FindReviewsRequest.newBuilder()
                    .setFilter(FindReviewsRequest.Filter.newBuilder().setOwnerId(item.correlationId()))
                    .setPage(PageRequest.newBuilder().setPageToken(item.currencyCode()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = FxHedgeCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.FxHedgeCalculationService"));
        var got = upstream.recalculateFxHedges(RecalculateFxHedgesRequest.newBuilder().setFxHedgeId("default-mirror-fx-hedges-code").build());
        Row item = new Row(got.getBreakdown().getCurrencyCode(), Text.normalize(got.getResult().getCorrelationId()));
        Destination destination = new ReviewQueryDestination(channels);
        destination.forward(item);
    }
}
