package com.acme.finance.leasing.paymentschedule.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PaymentScheduleBaselineStores {
    private PaymentScheduleBaselineStores() {}

    public static PaymentScheduleBaselineStore newMemoryPaymentScheduleBaselineStore() {
        return new MemoryPaymentScheduleBaselineStore(new HashMap<>(), new ArrayList<>());
    }

    public static PaymentScheduleBaselineStore newCachedPaymentScheduleBaselineStore(PaymentScheduleBaselineStore inner, int ttl, Clock clock) {
        return new CachedPaymentScheduleBaselineStore(
                inner,
                Caches.<PaymentScheduleBaseline>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<PaymentScheduleBaseline> findPaymentScheduleBaselines(PaymentScheduleBaselineStore store, PaymentScheduleBaselineQuery query) {
        return query.apply(store.list());
    }
}
