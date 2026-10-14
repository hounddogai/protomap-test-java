package com.acme.finance.revrec.billing.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalBillingBudgetStores {
    private RegionalBillingBudgetStores() {}

    public static RegionalBillingBudgetStore newMemoryRegionalBillingBudgetStore() {
        return new MemoryRegionalBillingBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalBillingBudgetStore newCachedRegionalBillingBudgetStore(RegionalBillingBudgetStore inner, int ttl, Clock clock) {
        return new CachedRegionalBillingBudgetStore(
                inner,
                Caches.<RegionalBillingBudget>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<RegionalBillingBudget> findRegionalBillingBudgets(RegionalBillingBudgetStore store, RegionalBillingBudgetQuery query) {
        return query.apply(store.list());
    }
}
