package com.acme.finance.closeops.consolidation.request;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientConsolidationAllocationStores {
    private LenientConsolidationAllocationStores() {}

    public static LenientConsolidationAllocationStore newMemoryLenientConsolidationAllocationStore() {
        return new MemoryLenientConsolidationAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientConsolidationAllocationStore newCachedLenientConsolidationAllocationStore(LenientConsolidationAllocationStore inner, int ttl, Clock clock) {
        return new CachedLenientConsolidationAllocationStore(
                inner,
                Caches.<LenientConsolidationAllocation>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<LenientConsolidationAllocation> findLenientConsolidationAllocations(LenientConsolidationAllocationStore store, LenientConsolidationAllocationQuery query) {
        return query.apply(store.list());
    }
}
