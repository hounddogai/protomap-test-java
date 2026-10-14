package com.acme.finance.leasing.paymentschedule.rollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PaymentScheduleRollupStores {
    private PaymentScheduleRollupStores() {}

    public static PaymentScheduleRollupStore newMemoryPaymentScheduleRollupStore() {
        return new MemoryPaymentScheduleRollupStore(new HashMap<>(), new ArrayList<>());
    }

    public static PaymentScheduleRollupStore newCachedPaymentScheduleRollupStore(PaymentScheduleRollupStore inner, int ttl, Clock clock) {
        return new CachedPaymentScheduleRollupStore(
                inner,
                Caches.<PaymentScheduleRollup>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<PaymentScheduleRollup> findPaymentScheduleRollups(PaymentScheduleRollupStore store, PaymentScheduleRollupQuery query) {
        return query.apply(store.list());
    }
}
