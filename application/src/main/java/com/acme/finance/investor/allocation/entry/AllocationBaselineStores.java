package com.acme.finance.investor.allocation.entry;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AllocationBaselineStores {
    private AllocationBaselineStores() {}

    public static AllocationBaselineStore newMemoryAllocationBaselineStore() {
        return new MemoryAllocationBaselineStore(new HashMap<>(), new ArrayList<>());
    }

    public static AllocationBaselineStore newCachedAllocationBaselineStore(AllocationBaselineStore inner, int ttl, Clock clock) {
        return new CachedAllocationBaselineStore(inner, Caches.<AllocationBaseline>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<AllocationBaseline> findAllocationBaselines(AllocationBaselineStore store, AllocationBaselineQuery query) {
        return query.apply(store.list());
    }
}
