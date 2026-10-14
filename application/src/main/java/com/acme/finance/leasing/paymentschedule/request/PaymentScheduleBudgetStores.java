package com.acme.finance.leasing.paymentschedule.request;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PaymentScheduleBudgetStores {
    private PaymentScheduleBudgetStores() {}

    public static PaymentScheduleBudgetStore newMemoryPaymentScheduleBudgetStore() {
        return new MemoryPaymentScheduleBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static PaymentScheduleBudgetStore newCachedPaymentScheduleBudgetStore(PaymentScheduleBudgetStore inner, int ttl, Clock clock) {
        return new CachedPaymentScheduleBudgetStore(
                inner,
                Caches.<PaymentScheduleBudget>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<PaymentScheduleBudget> findPaymentScheduleBudgets(PaymentScheduleBudgetStore store, PaymentScheduleBudgetQuery query) {
        return query.apply(store.list());
    }
}
