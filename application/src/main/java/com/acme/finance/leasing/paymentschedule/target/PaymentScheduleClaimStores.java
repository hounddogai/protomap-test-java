package com.acme.finance.leasing.paymentschedule.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PaymentScheduleClaimStores {
    private PaymentScheduleClaimStores() {}

    public static PaymentScheduleClaimStore newMemoryPaymentScheduleClaimStore() {
        return new MemoryPaymentScheduleClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static PaymentScheduleClaimStore newCachedPaymentScheduleClaimStore(PaymentScheduleClaimStore inner, int ttl, Clock clock) {
        return new CachedPaymentScheduleClaimStore(
                inner,
                Caches.<PaymentScheduleClaim>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<PaymentScheduleClaim> findPaymentScheduleClaims(PaymentScheduleClaimStore store, PaymentScheduleClaimQuery query) {
        return query.apply(store.list());
    }
}
