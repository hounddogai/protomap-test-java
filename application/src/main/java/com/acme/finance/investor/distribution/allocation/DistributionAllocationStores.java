package com.acme.finance.investor.distribution.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DistributionAllocationStores {
    private DistributionAllocationStores() {}

    public static DistributionAllocationStore newMemoryDistributionAllocationStore() {
        return new MemoryDistributionAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static DistributionAllocationStore newCachedDistributionAllocationStore(DistributionAllocationStore inner, int ttl, Clock clock) {
        return new CachedDistributionAllocationStore(
                inner,
                Caches.<DistributionAllocation>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<DistributionAllocation> findDistributionAllocations(DistributionAllocationStore store, DistributionAllocationQuery query) {
        return query.apply(store.list());
    }
}
