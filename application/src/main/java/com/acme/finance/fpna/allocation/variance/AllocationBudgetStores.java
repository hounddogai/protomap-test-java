package com.acme.finance.fpna.allocation.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AllocationBudgetStores {
    private AllocationBudgetStores() {}

    public static AllocationBudgetStore newMemoryAllocationBudgetStore() {
        return new MemoryAllocationBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static AllocationBudgetStore newCachedAllocationBudgetStore(AllocationBudgetStore inner, int ttl, Clock clock) {
        return new CachedAllocationBudgetStore(inner, Caches.<AllocationBudget>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<AllocationBudget> findAllocationBudgets(AllocationBudgetStore store, AllocationBudgetQuery query) {
        return query.apply(store.list());
    }
}
