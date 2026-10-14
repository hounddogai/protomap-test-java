package com.acme.finance.closeops.consolidation.digest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ConsolidationAllocationStores {
    private ConsolidationAllocationStores() {}

    public static ConsolidationAllocationStore newMemoryConsolidationAllocationStore() {
        return new MemoryConsolidationAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static ConsolidationAllocationStore newCachedConsolidationAllocationStore(ConsolidationAllocationStore inner, int ttl, Clock clock) {
        return new CachedConsolidationAllocationStore(
                inner,
                Caches.<ConsolidationAllocation>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<ConsolidationAllocation> findConsolidationAllocations(ConsolidationAllocationStore store, ConsolidationAllocationQuery query) {
        return query.apply(store.list());
    }
}
