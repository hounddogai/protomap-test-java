package com.acme.finance.ops.spendctlbackfill;

import com.acme.audit.v1.NormalizeRetentionPolicyRequest;
import com.acme.audit.v1.RetentionPolicyValidationServiceGrpc;
import com.acme.catalog.v1.BrowseProductsRequest;
import com.acme.catalog.v1.ProductQueryServiceGrpc;
import com.acme.common.v1.PageRequest;
import com.acme.expenses.v1.MileageClaimLifecycleServiceGrpc;
import com.acme.expenses.v1.ScheduleMileageClaimExpiryRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.subscriptions.v1.ListSubscriptionsRequest;
import com.acme.subscriptions.v1.SubscriptionServiceGrpc;
import com.acme.ticketing.v1.LookupTicketRequest;
import com.acme.ticketing.v1.TicketQueryServiceGrpc;

/** Reads acme.expenses.v1.MileageClaimLifecycleService/ScheduleMileageClaimExpiry and hands what it keeps to the writer of its kind. */
final class RouteMileageClaimExpiryId {
    private RouteMileageClaimExpiryId() {}

    /** What the job keeps of each ScheduleMileageClaimExpiry response. */
    record Fields(String referenceId, String notes) {}

    /** Hands each entry on, after noting it. */
    abstract static class Writer {
        final void forward(Fields entry) {
            System.out.println("handing off " + entry.referenceId());
            perform(entry);
        }

        protected abstract void perform(Fields entry);
    }

    /** Hands entries to acme.catalog.v1.ProductQueryService. */
    static final class ProductQueryWriter extends Writer {
        private final ProductQueryServiceGrpc.ProductQueryServiceBlockingStub stub;

        ProductQueryWriter(ChannelRegistry channels) {
            this.stub = ProductQueryServiceGrpc.newBlockingStub(channels.lookup("acme.catalog.v1.ProductQueryService"));
        }

        @Override
        protected void perform(Fields entry) {
            stub.browseProducts(BrowseProductsRequest.newBuilder()
                    .setFilter(BrowseProductsRequest.Filter.newBuilder().setOwnerId(entry.referenceId()).setQuery(entry.notes()))
                    .build());
        }
    }

    /** Sends entries to acme.ticketing.v1.TicketQueryService. */
    static final class TicketQueryWriter extends Writer {
        private final TicketQueryServiceGrpc.TicketQueryServiceBlockingStub stub;

        TicketQueryWriter(ChannelRegistry channels) {
            this.stub = TicketQueryServiceGrpc.newBlockingStub(channels.lookup("acme.ticketing.v1.TicketQueryService"));
        }

        @Override
        protected void perform(Fields entry) {
            stub.lookupTicket(LookupTicketRequest.newBuilder().setTicketId(entry.referenceId()).build());
        }
    }

    /** Writes entries to acme.audit.v1.RetentionPolicyValidationService. */
    static final class RetentionPolicyValidationWriter extends Writer {
        private final RetentionPolicyValidationServiceGrpc.RetentionPolicyValidationServiceBlockingStub stub;

        RetentionPolicyValidationWriter(ChannelRegistry channels) {
            this.stub = RetentionPolicyValidationServiceGrpc.newBlockingStub(channels.lookup("acme.audit.v1.RetentionPolicyValidationService"));
        }

        @Override
        protected void perform(Fields entry) {
            stub.normalizeRetentionPolicy(NormalizeRetentionPolicyRequest.newBuilder()
                    .setReason(entry.notes())
                    .setRetentionPolicyId(entry.referenceId())
                    .build());
        }
    }

    /** Passes entries to acme.subscriptions.v1.SubscriptionService. */
    static final class SubscriptionWriter extends Writer {
        private final SubscriptionServiceGrpc.SubscriptionServiceBlockingStub stub;

        SubscriptionWriter(ChannelRegistry channels) {
            this.stub = SubscriptionServiceGrpc.newBlockingStub(channels.lookup("acme.subscriptions.v1.SubscriptionService"));
        }

        @Override
        protected void perform(Fields entry) {
            stub.listSubscriptions(ListSubscriptionsRequest.newBuilder()
                    .setPage(PageRequest.newBuilder().setPageToken(entry.referenceId()))
                    .setFilter(ListSubscriptionsRequest.Filter.newBuilder().setOwnerId(entry.notes()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = MileageClaimLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.expenses.v1.MileageClaimLifecycleService"));
        var got = reader.scheduleMileageClaimExpiry(ScheduleMileageClaimExpiryRequest.newBuilder().setMileageClaimId("current-route-mileage-claim-expiry-id").build());
        Fields entry = new Fields(
                got.getOutcome().getReferenceId(),
                Text.normalize(got.getMileageClaim().getNotes()));
        Writer writer = new SubscriptionWriter(channels);
        writer.forward(entry);
    }
}
