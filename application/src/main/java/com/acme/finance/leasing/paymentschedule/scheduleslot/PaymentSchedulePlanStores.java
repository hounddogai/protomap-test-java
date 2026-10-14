package com.acme.finance.leasing.paymentschedule.scheduleslot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PaymentSchedulePlanStores {
    private PaymentSchedulePlanStores() {}

    public static PaymentSchedulePlanStore newMemoryPaymentSchedulePlanStore() {
        return new MemoryPaymentSchedulePlanStore(new HashMap<>(), new ArrayList<>());
    }

    public static PaymentSchedulePlanStore newCachedPaymentSchedulePlanStore(PaymentSchedulePlanStore inner, int ttl, Clock clock) {
        return new CachedPaymentSchedulePlanStore(
                inner,
                Caches.<PaymentSchedulePlan>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<PaymentSchedulePlan> findPaymentSchedulePlans(PaymentSchedulePlanStore store, PaymentSchedulePlanQuery query) {
        return query.apply(store.list());
    }
}
