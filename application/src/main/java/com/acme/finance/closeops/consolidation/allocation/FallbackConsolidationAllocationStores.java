package com.acme.finance.closeops.consolidation.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackConsolidationAllocationStores {
    private FallbackConsolidationAllocationStores() {}

    public static FallbackConsolidationAllocationStore newMemoryFallbackConsolidationAllocationStore() {
        return new MemoryFallbackConsolidationAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackConsolidationAllocationStore newCachedFallbackConsolidationAllocationStore(FallbackConsolidationAllocationStore inner, int ttl, Clock clock) {
        return new CachedFallbackConsolidationAllocationStore(
                inner,
                Caches.<FallbackConsolidationAllocation>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<FallbackConsolidationAllocation> findFallbackConsolidationAllocations(FallbackConsolidationAllocationStore store, FallbackConsolidationAllocationQuery query) {
        return query.apply(store.list());
    }
}
