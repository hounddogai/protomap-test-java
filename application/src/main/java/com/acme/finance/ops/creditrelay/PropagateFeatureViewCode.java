package com.acme.finance.ops.creditrelay;

import com.acme.careplans.v1.CarePlan;
import com.acme.careplans.v1.CarePlanServiceGrpc;
import com.acme.careplans.v1.UpdateCarePlanRequest;
import com.acme.checkout.v1.CheckoutSession;
import com.acme.checkout.v1.CheckoutSessionServiceGrpc;
import com.acme.checkout.v1.CloneCheckoutSessionRequest;
import com.acme.featurestore.v1.FeatureViewCalculationServiceGrpc;
import com.acme.featurestore.v1.QuoteFeatureViewRequest;
import com.acme.finance.kit.text.Text;
import com.acme.finance.platform.ChannelRegistry;
import java.util.Map;

/** Reads acme.featurestore.v1.FeatureViewCalculationService/QuoteFeatureView and hands what it keeps to the destination of its kind. */
final class PropagateFeatureViewCode {
    private PropagateFeatureViewCode() {}

    /** What the job keeps of each QuoteFeatureView response. */
    record Entry(String currencyCode, String correlationId) {}

    /** Where the job hands each entry. */
    interface Destination {
        void deliver(Entry entry);
    }

    /** Sends entries to acme.careplans.v1.CarePlanService. */
    static final class CarePlanDestination implements Destination {
        private final CarePlanServiceGrpc.CarePlanServiceBlockingStub stub;

        CarePlanDestination(ChannelRegistry channels) {
            this.stub = CarePlanServiceGrpc.newBlockingStub(channels.lookup("acme.careplans.v1.CarePlanService"));
        }

        @Override
        public void deliver(Entry entry) {
            stub.updateCarePlan(UpdateCarePlanRequest.newBuilder()
                    .setCarePlan(CarePlan.newBuilder().setCarePlanId(entry.currencyCode()))
                    .build());
        }
    }

    /** Hands entries to acme.checkout.v1.CheckoutSessionService. */
    static final class CheckoutSessionDestination implements Destination {
        private final CheckoutSessionServiceGrpc.CheckoutSessionServiceBlockingStub stub;

        CheckoutSessionDestination(ChannelRegistry channels) {
            this.stub = CheckoutSessionServiceGrpc.newBlockingStub(channels.lookup("acme.checkout.v1.CheckoutSessionService"));
        }

        @Override
        public void deliver(Entry entry) {
            stub.cloneCheckoutSession(CloneCheckoutSessionRequest.newBuilder()
                    .setCheckoutSession(CheckoutSession.newBuilder().setCheckoutSessionId(entry.currencyCode()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var upstream = FeatureViewCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.featurestore.v1.FeatureViewCalculationService"));
        var reply = upstream.quoteFeatureView(QuoteFeatureViewRequest.newBuilder().setReason("primary-propagate-feature-view-code").build());
        Entry entry = new Entry(
                Text.normalize(reply.getBreakdown().getCurrencyCode()),
                reply.getResult().getCorrelationId());
        routePropagateFeatureViewCode("checkout-session", entry, Map.of(
                "care-plan", new CarePlanDestination(channels),
                "checkout-session", new CheckoutSessionDestination(channels)));
    }

    /** Hands an entry to the destination registered for its kind. */
    static void routePropagateFeatureViewCode(String kind, Entry entry, Map<String, Destination> registry) {
        Destination destination = registry.get(kind);
        if (destination == null) {
            throw new IllegalStateException("nothing registered for " + kind);
        }
        destination.deliver(entry);
    }
}
