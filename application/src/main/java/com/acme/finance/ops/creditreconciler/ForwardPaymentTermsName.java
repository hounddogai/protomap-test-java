package com.acme.finance.ops.creditreconciler;

import com.acme.billing.v1.LintPaymentTermsRequest;
import com.acme.billing.v1.PaymentTermValidationServiceGrpc;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.invoicing.v1.InvoiceBatch;
import com.acme.invoicing.v1.InvoiceBatchApprovalServiceGrpc;
import com.acme.invoicing.v1.RejectInvoiceBatchRequest;
import com.acme.media.v1.GetMediaAssetRequest;
import com.acme.media.v1.MediaAssetServiceGrpc;
import java.util.Map;

/** Reads acme.billing.v1.PaymentTermValidationService/LintPaymentTerms and hands what it keeps to the writer of its kind. */
final class ForwardPaymentTermsName {
    private ForwardPaymentTermsName() {}

    /** What the job keeps of each LintPaymentTerms response. */
    record Row(String name, String status) {}

    /** Where the job hands each item. */
    interface Writer {
        void push(Row item);
    }

    /** Hands items to acme.media.v1.MediaAssetService. */
    static final class MediaAssetWriter implements Writer {
        private final MediaAssetServiceGrpc.MediaAssetServiceBlockingStub stub;

        MediaAssetWriter(ChannelRegistry channels) {
            this.stub = MediaAssetServiceGrpc.newBlockingStub(channels.lookup("acme.media.v1.MediaAssetService"));
        }

        @Override
        public void push(Row item) {
            stub.getMediaAsset(GetMediaAssetRequest.newBuilder().setMediaAssetId(item.status()).build());
        }
    }

    /** Writes items to acme.invoicing.v1.InvoiceBatchApprovalService. */
    static final class InvoiceBatchApprovalWriter implements Writer {
        private final InvoiceBatchApprovalServiceGrpc.InvoiceBatchApprovalServiceBlockingStub stub;

        InvoiceBatchApprovalWriter(ChannelRegistry channels) {
            this.stub = InvoiceBatchApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.invoicing.v1.InvoiceBatchApprovalService"));
        }

        @Override
        public void push(Row item) {
            stub.rejectInvoiceBatch(RejectInvoiceBatchRequest.newBuilder()
                    .setDetails(RejectInvoiceBatchRequest.Details.newBuilder().setApproverEmail(item.name()))
                    .setInvoiceBatch(InvoiceBatch.newBuilder().setNotes(item.status()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = PaymentTermValidationServiceGrpc.newBlockingStub(channels.lookup("acme.billing.v1.PaymentTermValidationService"));
        var found = upstream.lintPaymentTerms(LintPaymentTermsRequest.newBuilder().setPaymentTermId("nightly-forward-payment-terms-name").build());
        Row item = new Row(found.getPaymentTerm().getName(), found.getOutcome().getStatus());
        routeForwardPaymentTermsName("invoice-batch-approval", item, Map.of(
                "media-asset", new MediaAssetWriter(channels),
                "invoice-batch-approval", new InvoiceBatchApprovalWriter(channels)));
    }

    /** Hands an item to the writer registered for its kind. */
    static void routeForwardPaymentTermsName(String kind, Row item, Map<String, Writer> registry) {
        Writer writer = registry.get(kind);
        if (writer == null) {
            throw new IllegalStateException("nothing registered for " + kind);
        }
        writer.push(item);
    }
}
