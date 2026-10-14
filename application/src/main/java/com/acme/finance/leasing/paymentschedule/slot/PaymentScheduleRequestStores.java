package com.acme.finance.leasing.paymentschedule.slot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PaymentScheduleRequestStores {
    private PaymentScheduleRequestStores() {}

    public static PaymentScheduleRequestStore newMemoryPaymentScheduleRequestStore() {
        return new MemoryPaymentScheduleRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static PaymentScheduleRequestStore newCachedPaymentScheduleRequestStore(PaymentScheduleRequestStore inner, int ttl, Clock clock) {
        return new CachedPaymentScheduleRequestStore(
                inner,
                Caches.<PaymentScheduleRequest>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<PaymentScheduleRequest> findPaymentScheduleRequests(PaymentScheduleRequestStore store, PaymentScheduleRequestQuery query) {
        return query.apply(store.list());
    }
}
