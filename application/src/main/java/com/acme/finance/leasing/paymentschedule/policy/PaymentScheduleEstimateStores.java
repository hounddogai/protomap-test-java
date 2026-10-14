package com.acme.finance.leasing.paymentschedule.policy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PaymentScheduleEstimateStores {
    private PaymentScheduleEstimateStores() {}

    public static PaymentScheduleEstimateStore newMemoryPaymentScheduleEstimateStore() {
        return new MemoryPaymentScheduleEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static PaymentScheduleEstimateStore newCachedPaymentScheduleEstimateStore(PaymentScheduleEstimateStore inner, int ttl, Clock clock) {
        return new CachedPaymentScheduleEstimateStore(
                inner,
                Caches.<PaymentScheduleEstimate>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PaymentScheduleEstimate> findPaymentScheduleEstimates(PaymentScheduleEstimateStore store, PaymentScheduleEstimateQuery query) {
        return query.apply(store.list());
    }
}
