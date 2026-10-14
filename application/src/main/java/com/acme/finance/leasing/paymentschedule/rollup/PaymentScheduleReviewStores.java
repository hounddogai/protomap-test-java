package com.acme.finance.leasing.paymentschedule.rollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PaymentScheduleReviewStores {
    private PaymentScheduleReviewStores() {}

    public static PaymentScheduleReviewStore newMemoryPaymentScheduleReviewStore() {
        return new MemoryPaymentScheduleReviewStore(new HashMap<>(), new ArrayList<>());
    }

    public static PaymentScheduleReviewStore newCachedPaymentScheduleReviewStore(PaymentScheduleReviewStore inner, int ttl, Clock clock) {
        return new CachedPaymentScheduleReviewStore(
                inner,
                Caches.<PaymentScheduleReview>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<PaymentScheduleReview> findPaymentScheduleReviews(PaymentScheduleReviewStore store, PaymentScheduleReviewQuery query) {
        return query.apply(store.list());
    }
}
