package com.acme.finance.leasing.paymentschedule.scheduleslot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PaymentScheduleExceptionStores {
    private PaymentScheduleExceptionStores() {}

    public static PaymentScheduleExceptionStore newMemoryPaymentScheduleExceptionStore() {
        return new MemoryPaymentScheduleExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static PaymentScheduleExceptionStore newCachedPaymentScheduleExceptionStore(PaymentScheduleExceptionStore inner, int ttl, Clock clock) {
        return new CachedPaymentScheduleExceptionStore(
                inner,
                Caches.<PaymentScheduleException>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<PaymentScheduleException> findPaymentScheduleExceptions(PaymentScheduleExceptionStore store, PaymentScheduleExceptionQuery query) {
        return query.apply(store.list());
    }
}
