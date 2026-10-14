package com.acme.finance.taxops.provision.digest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ProvisionBudgetStores {
    private ProvisionBudgetStores() {}

    public static ProvisionBudgetStore newMemoryProvisionBudgetStore() {
        return new MemoryProvisionBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static ProvisionBudgetStore newCachedProvisionBudgetStore(ProvisionBudgetStore inner, int ttl, Clock clock) {
        return new CachedProvisionBudgetStore(inner, Caches.<ProvisionBudget>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ProvisionBudget> findProvisionBudgets(ProvisionBudgetStore store, ProvisionBudgetQuery query) {
        return query.apply(store.list());
    }
}
