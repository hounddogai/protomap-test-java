package com.acme.finance.leasing.paymentschedule.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PaymentScheduleBatchStores {
    private PaymentScheduleBatchStores() {}

    public static PaymentScheduleBatchStore newMemoryPaymentScheduleBatchStore() {
        return new MemoryPaymentScheduleBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static PaymentScheduleBatchStore newCachedPaymentScheduleBatchStore(PaymentScheduleBatchStore inner, int ttl, Clock clock) {
        return new CachedPaymentScheduleBatchStore(
                inner,
                Caches.<PaymentScheduleBatch>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<PaymentScheduleBatch> findPaymentScheduleBatches(PaymentScheduleBatchStore store, PaymentScheduleBatchQuery query) {
        return query.apply(store.list());
    }
}
