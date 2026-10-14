package com.acme.finance.taxops.nexus.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalNexusEstimateStores {
    private GlobalNexusEstimateStores() {}

    public static GlobalNexusEstimateStore newMemoryGlobalNexusEstimateStore() {
        return new MemoryGlobalNexusEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalNexusEstimateStore newCachedGlobalNexusEstimateStore(GlobalNexusEstimateStore inner, int ttl, Clock clock) {
        return new CachedGlobalNexusEstimateStore(
                inner,
                Caches.<GlobalNexusEstimate>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<GlobalNexusEstimate> findGlobalNexusEstimates(GlobalNexusEstimateStore store, GlobalNexusEstimateQuery query) {
        return query.apply(store.list());
    }
}
