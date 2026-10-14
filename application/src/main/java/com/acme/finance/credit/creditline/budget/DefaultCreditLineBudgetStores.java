package com.acme.finance.credit.creditline.budget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultCreditLineBudgetStores {
    private DefaultCreditLineBudgetStores() {}

    public static DefaultCreditLineBudgetStore newMemoryDefaultCreditLineBudgetStore() {
        return new MemoryDefaultCreditLineBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultCreditLineBudgetStore newCachedDefaultCreditLineBudgetStore(DefaultCreditLineBudgetStore inner, int ttl, Clock clock) {
        return new CachedDefaultCreditLineBudgetStore(
                inner,
                Caches.<DefaultCreditLineBudget>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<DefaultCreditLineBudget> findDefaultCreditLineBudgets(DefaultCreditLineBudgetStore store, DefaultCreditLineBudgetQuery query) {
        return query.apply(store.list());
    }
}
