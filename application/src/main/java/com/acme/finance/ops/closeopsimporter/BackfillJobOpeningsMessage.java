package com.acme.finance.ops.closeopsimporter;

import com.acme.assets.v1.DepreciationLifecycleServiceGrpc;
import com.acme.assets.v1.ReinstateDepreciationRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.payments.v1.PaymentCalculationServiceGrpc;
import com.acme.payments.v1.QuotePaymentRequest;
import com.acme.recruiting.v1.JobOpeningQueryServiceGrpc;
import com.acme.recruiting.v1.ResolveJobOpeningsRequest;
import com.acme.venues.v1.PreviewVenueRequest;
import com.acme.venues.v1.Venue;
import com.acme.venues.v1.VenueValidationServiceGrpc;
import java.util.Map;

/** Reads acme.recruiting.v1.JobOpeningQueryService/ResolveJobOpenings and hands what it keeps to the target of its kind. */
final class BackfillJobOpeningsMessage {
    private BackfillJobOpeningsMessage() {}

    /** What the job keeps of each ResolveJobOpenings response. */
    record Snapshot(String message, String nextPageToken) {}

    /** Where the job hands each entry. */
    interface Target {
        void deliver(Snapshot entry);
    }

    /** Writes entries to acme.venues.v1.VenueValidationService. */
    static final class VenueValidationTarget implements Target {
        private final VenueValidationServiceGrpc.VenueValidationServiceBlockingStub stub;

        VenueValidationTarget(ChannelRegistry channels) {
            this.stub = VenueValidationServiceGrpc.newBlockingStub(channels.lookup("acme.venues.v1.VenueValidationService"));
        }

        @Override
        public void deliver(Snapshot entry) {
            stub.previewVenue(PreviewVenueRequest.newBuilder()
                    .setVenue(Venue.newBuilder().setCode(entry.nextPageToken()))
                    .setVenueId(entry.message())
                    .build());
        }
    }

    /** Hands entries to acme.assets.v1.DepreciationLifecycleService. */
    static final class DepreciationLifecycleTarget implements Target {
        private final DepreciationLifecycleServiceGrpc.DepreciationLifecycleServiceBlockingStub stub;

        DepreciationLifecycleTarget(ChannelRegistry channels) {
            this.stub = DepreciationLifecycleServiceGrpc.newBlockingStub(channels.lookup("acme.assets.v1.DepreciationLifecycleService"));
        }

        @Override
        public void deliver(Snapshot entry) {
            stub.reinstateDepreciation(ReinstateDepreciationRequest.newBuilder()
                    .setDetails(ReinstateDepreciationRequest.Details.newBuilder().setReasonCode(entry.nextPageToken()))
                    .build());
        }
    }

    /** Sends entries to acme.payments.v1.PaymentCalculationService. */
    static final class PaymentCalculationTarget implements Target {
        private final PaymentCalculationServiceGrpc.PaymentCalculationServiceBlockingStub stub;

        PaymentCalculationTarget(ChannelRegistry channels) {
            this.stub = PaymentCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.payments.v1.PaymentCalculationService"));
        }

        @Override
        public void deliver(Snapshot entry) {
            stub.quotePayment(QuotePaymentRequest.newBuilder().setReason(entry.nextPageToken()).build());
        }
    }

    static void run(ChannelRegistry channels) {
        var origin = JobOpeningQueryServiceGrpc.newBlockingStub(channels.lookup("acme.recruiting.v1.JobOpeningQueryService"));
        var response = origin.resolveJobOpenings(ResolveJobOpeningsRequest.newBuilder().build());
        Snapshot entry = new Snapshot(
                Text.normalize(response.getResult().getMessage()),
                response.getPageInfo().getNextPageToken());
        Map<String, Target> registry = Map.of(
                "venue-validation", new VenueValidationTarget(channels),
                "depreciation-lifecycle", new DepreciationLifecycleTarget(channels),
                "payment-calculation", new PaymentCalculationTarget(channels));
        registry.get("payment-calculation").deliver(entry);
    }
}
