package com.acme.finance.leasing.renewal.renewaldraft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RenewalBudgetStores {
    private RenewalBudgetStores() {}

    public static RenewalBudgetStore newMemoryRenewalBudgetStore() {
        return new MemoryRenewalBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static RenewalBudgetStore newCachedRenewalBudgetStore(RenewalBudgetStore inner, int ttl, Clock clock) {
        return new CachedRenewalBudgetStore(inner, Caches.<RenewalBudget>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<RenewalBudget> findRenewalBudgets(RenewalBudgetStore store, RenewalBudgetQuery query) {
        return query.apply(store.list());
    }
}
