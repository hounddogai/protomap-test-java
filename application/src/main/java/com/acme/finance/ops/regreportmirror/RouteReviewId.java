package com.acme.finance.ops.regreportmirror;

import com.acme.billing.v1.BillingAccountQueryServiceGrpc;
import com.acme.billing.v1.BrowseBillingAccountsRequest;
import com.acme.common.v1.PageRequest;
import com.acme.expenses.v1.ReceiptLifecycleServiceGrpc;
import com.acme.expenses.v1.ReinstateReceiptRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.forms.v1.FormServiceGrpc;
import com.acme.forms.v1.ListFormsRequest;
import com.acme.performance.v1.PeekReviewRequest;
import com.acme.performance.v1.ReviewQueryServiceGrpc;
import java.util.Map;

/** Reads acme.performance.v1.ReviewQueryService/PeekReview and hands what it keeps to the sink of its kind. */
final class RouteReviewId {
    private RouteReviewId() {}

    /** What the job keeps of each PeekReview response. */
    record Fields(String correlationId, String reviewId, String message, String notes) {}

    /** Where the job hands each entry. */
    interface Sink {
        void apply(Fields entry);
    }

    /** Writes entries to acme.expenses.v1.ReceiptLifecycleService. */
    static final class ReceiptLifecycleSink implements Sink {
        private final ReceiptLifecycleServiceGrpc.ReceiptLifecycleServiceBlockingStub stub;

        ReceiptLifecycleSink(ChannelRegistry channels) {
            this.stub = ReceiptLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.ReceiptLifecycleService"));
        }

        @Override
        public void apply(Fields entry) {
            stub.reinstateReceipt(ReinstateReceiptRequest.newBuilder()
                    .setReason(entry.notes())
                    .setDetails(ReinstateReceiptRequest.Details.newBuilder().setReasonCode(entry.correlationId()))
                    .setReceiptId(entry.message())
                    .build());
        }
    }

    /** Passes entries to acme.forms.v1.FormService. */
    static final class FormSink implements Sink {
        private final FormServiceGrpc.FormServiceBlockingStub stub;

        FormSink(ChannelRegistry channels) {
            this.stub = FormServiceGrpc.newBlockingStub(channels.lookup("acme.forms.v1.FormService"));
        }

        @Override
        public void apply(Fields entry) {
            stub.listForms(ListFormsRequest.newBuilder()
                    .setFilter(ListFormsRequest.Filter.newBuilder().setRegion(entry.reviewId()).setQuery(entry.correlationId()))
                    .build());
        }
    }

    /** Passes entries to acme.billing.v1.BillingAccountQueryService. */
    static final class BillingAccountQuerySink implements Sink {
        private final BillingAccountQueryServiceGrpc.BillingAccountQueryServiceBlockingStub stub;

        BillingAccountQuerySink(ChannelRegistry channels) {
            this.stub = BillingAccountQueryServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.BillingAccountQueryService"));
        }

        @Override
        public void apply(Fields entry) {
            stub.browseBillingAccounts(BrowseBillingAccountsRequest.newBuilder()
                    .setFilter(BrowseBillingAccountsRequest.Filter.newBuilder().setOwnerId(entry.notes()).setRegion(entry.correlationId()))
                    .setPage(PageRequest.newBuilder().setPageToken(entry.message()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = ReviewQueryServiceGrpc.newBlockingStub(channels.lookup("acme.performance.v1.ReviewQueryService"));
        var reply = upstream.peekReview(PeekReviewRequest.newBuilder().setReviewId("default-route-review-id").build());
        Fields entry = new Fields(
                Text.normalize(reply.getResult().getCorrelationId()),
                Text.normalize(reply.getReview().getReviewId()),
                reply.getResult().getMessage(),
                reply.getReview().getNotes());
        Map<String, Sink> registry = Map.of(
                "receipt-lifecycle", new ReceiptLifecycleSink(channels),
                "form", new FormSink(channels),
                "billing-account-query", new BillingAccountQuerySink(channels));
        registry.get("form").apply(entry);
    }
}
