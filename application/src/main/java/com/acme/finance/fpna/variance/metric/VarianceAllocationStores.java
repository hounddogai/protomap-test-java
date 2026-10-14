package com.acme.finance.fpna.variance.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VarianceAllocationStores {
    private VarianceAllocationStores() {}

    public static VarianceAllocationStore newMemoryVarianceAllocationStore() {
        return new MemoryVarianceAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static VarianceAllocationStore newCachedVarianceAllocationStore(VarianceAllocationStore inner, int ttl, Clock clock) {
        return new CachedVarianceAllocationStore(inner, Caches.<VarianceAllocation>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<VarianceAllocation> findVarianceAllocations(VarianceAllocationStore store, VarianceAllocationQuery query) {
        return query.apply(store.list());
    }
}
