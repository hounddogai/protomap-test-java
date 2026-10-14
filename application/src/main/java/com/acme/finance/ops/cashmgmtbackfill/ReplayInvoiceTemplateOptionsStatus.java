package com.acme.finance.ops.cashmgmtbackfill;

import com.acme.customers.v1.CustomerSegmentSyncServiceGrpc;
import com.acme.customers.v1.ListCustomerSegmentConflictsRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.forms.v1.ExplainFormCalculationRequest;
import com.acme.forms.v1.FormCalculationServiceGrpc;
import com.acme.invoicing.v1.CompareInvoiceTemplateOptionsRequest;
import com.acme.invoicing.v1.InvoiceTemplateCalculationServiceGrpc;
import com.acme.performance.v1.GetReviewRequest;
import com.acme.performance.v1.ReviewServiceGrpc;

/** Reads acme.invoicing.v1.InvoiceTemplateCalculationService/CompareInvoiceTemplateOptions and hands what it keeps to the writer of its kind. */
final class ReplayInvoiceTemplateOptionsStatus {
    private ReplayInvoiceTemplateOptionsStatus() {}

    /** What the job keeps of each CompareInvoiceTemplateOptions response. */
    record Extract(String status, String currencyCode) {}

    /** Where the job hands each snapshot. */
    interface Writer {
        void deliver(Extract snapshot);
    }

    /** Passes snapshots to acme.customers.v1.CustomerSegmentSyncService. */
    static final class CustomerSegmentSyncWriter implements Writer {
        private final CustomerSegmentSyncServiceGrpc.CustomerSegmentSyncServiceBlockingStub stub;

        CustomerSegmentSyncWriter(ChannelRegistry channels) {
            this.stub = CustomerSegmentSyncServiceGrpc.newBlockingStub(channels.lookup("acme.customers.v1.CustomerSegmentSyncService"));
        }

        @Override
        public void deliver(Extract snapshot) {
            stub.listCustomerSegmentConflicts(ListCustomerSegmentConflictsRequest.newBuilder()
                    .setFilter(ListCustomerSegmentConflictsRequest.Filter.newBuilder().setRegion(snapshot.currencyCode()).setOwnerId(snapshot.status()))
                    .build());
        }
    }

    /** Writes snapshots to acme.performance.v1.ReviewService. */
    static final class ReviewWriter implements Writer {
        private final ReviewServiceGrpc.ReviewServiceBlockingStub stub;

        ReviewWriter(ChannelRegistry channels) {
            this.stub = ReviewServiceGrpc.newBlockingStub(channels.lookup("acme.performance.v1.ReviewService"));
        }

        @Override
        public void deliver(Extract snapshot) {
            stub.getReview(GetReviewRequest.newBuilder().setReviewId(snapshot.status()).build());
        }
    }

    /** Writes snapshots to acme.forms.v1.FormCalculationService. */
    static final class FormCalculationWriter implements Writer {
        private final FormCalculationServiceGrpc.FormCalculationServiceBlockingStub stub;

        FormCalculationWriter(ChannelRegistry channels) {
            this.stub = FormCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.forms.v1.FormCalculationService"));
        }

        @Override
        public void deliver(Extract snapshot) {
            stub.explainFormCalculation(ExplainFormCalculationRequest.newBuilder()
                    .setDetails(ExplainFormCalculationRequest.Details.newBuilder().setLocale(snapshot.status()))
                    .setFormId(snapshot.currencyCode())
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = InvoiceTemplateCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.invoicing.v1.InvoiceTemplateCalculationService"));
        var response = origin.compareInvoiceTemplateOptions(CompareInvoiceTemplateOptionsRequest.newBuilder().setInvoiceTemplateId("nightly-replay-invoice-template-options-status").build());
        Extract snapshot = new Extract(response.getResult().getStatus(), response.getBreakdown().getCurrencyCode());
        dispatchReplayInvoiceTemplateOptionsStatus("form-calculation", snapshot, channels);
    }

    /** Hands a snapshot to the writer of its kind. */
    static void dispatchReplayInvoiceTemplateOptionsStatus(String kind, Extract snapshot, ChannelRegistry channels) {
        Writer writer = switch (kind) {
            case "customer-segment-sync" -> new CustomerSegmentSyncWriter(channels);
            case "review" -> new ReviewWriter(channels);
            case "form-calculation" -> new FormCalculationWriter(channels);
            default -> throw new IllegalArgumentException("unknown kind " + kind);
        };
        writer.deliver(snapshot);
    }
}
