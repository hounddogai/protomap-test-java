package com.acme.finance.leasing.paymentschedule.schedulerequest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PaymentScheduleCycleStores {
    private PaymentScheduleCycleStores() {}

    public static PaymentScheduleCycleStore newMemoryPaymentScheduleCycleStore() {
        return new MemoryPaymentScheduleCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static PaymentScheduleCycleStore newCachedPaymentScheduleCycleStore(PaymentScheduleCycleStore inner, int ttl, Clock clock) {
        return new CachedPaymentScheduleCycleStore(
                inner,
                Caches.<PaymentScheduleCycle>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<PaymentScheduleCycle> findPaymentScheduleCycles(PaymentScheduleCycleStore store, PaymentScheduleCycleQuery query) {
        return query.apply(store.list());
    }
}
