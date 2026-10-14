package com.acme.finance.fpna.allocation.profile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AllocationRollupStores {
    private AllocationRollupStores() {}

    public static AllocationRollupStore newMemoryAllocationRollupStore() {
        return new MemoryAllocationRollupStore(new HashMap<>(), new ArrayList<>());
    }

    public static AllocationRollupStore newCachedAllocationRollupStore(AllocationRollupStore inner, int ttl, Clock clock) {
        return new CachedAllocationRollupStore(inner, Caches.<AllocationRollup>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<AllocationRollup> findAllocationRollups(AllocationRollupStore store, AllocationRollupQuery query) {
        return query.apply(store.list());
    }
}
