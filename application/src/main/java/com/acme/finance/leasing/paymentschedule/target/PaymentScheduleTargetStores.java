package com.acme.finance.leasing.paymentschedule.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PaymentScheduleTargetStores {
    private PaymentScheduleTargetStores() {}

    public static PaymentScheduleTargetStore newMemoryPaymentScheduleTargetStore() {
        return new MemoryPaymentScheduleTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static PaymentScheduleTargetStore newCachedPaymentScheduleTargetStore(PaymentScheduleTargetStore inner, int ttl, Clock clock) {
        return new CachedPaymentScheduleTargetStore(
                inner,
                Caches.<PaymentScheduleTarget>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<PaymentScheduleTarget> findPaymentScheduleTargets(PaymentScheduleTargetStore store, PaymentScheduleTargetQuery query) {
        return query.apply(store.list());
    }
}
