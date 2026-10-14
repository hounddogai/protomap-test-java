package com.acme.finance.leasing.paymentschedule.agreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultPaymentScheduleBudgetStores {
    private DefaultPaymentScheduleBudgetStores() {}

    public static DefaultPaymentScheduleBudgetStore newMemoryDefaultPaymentScheduleBudgetStore() {
        return new MemoryDefaultPaymentScheduleBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultPaymentScheduleBudgetStore newCachedDefaultPaymentScheduleBudgetStore(DefaultPaymentScheduleBudgetStore inner, int ttl, Clock clock) {
        return new CachedDefaultPaymentScheduleBudgetStore(
                inner,
                Caches.<DefaultPaymentScheduleBudget>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<DefaultPaymentScheduleBudget> findDefaultPaymentScheduleBudgets(DefaultPaymentScheduleBudgetStore store, DefaultPaymentScheduleBudgetQuery query) {
        return query.apply(store.list());
    }
}
