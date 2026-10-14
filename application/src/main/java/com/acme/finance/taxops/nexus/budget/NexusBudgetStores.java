package com.acme.finance.taxops.nexus.budget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class NexusBudgetStores {
    private NexusBudgetStores() {}

    public static NexusBudgetStore newMemoryNexusBudgetStore() {
        return new MemoryNexusBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static NexusBudgetStore newCachedNexusBudgetStore(NexusBudgetStore inner, int ttl, Clock clock) {
        return new CachedNexusBudgetStore(inner, Caches.<NexusBudget>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<NexusBudget> findNexusBudgets(NexusBudgetStore store, NexusBudgetQuery query) {
        return query.apply(store.list());
    }
}
