package com.acme.finance.taxops.nexus.checkpoint;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredNexusEstimateStores {
    private TieredNexusEstimateStores() {}

    public static TieredNexusEstimateStore newMemoryTieredNexusEstimateStore() {
        return new MemoryTieredNexusEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredNexusEstimateStore newCachedTieredNexusEstimateStore(TieredNexusEstimateStore inner, int ttl, Clock clock) {
        return new CachedTieredNexusEstimateStore(
                inner,
                Caches.<TieredNexusEstimate>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<TieredNexusEstimate> findTieredNexusEstimates(TieredNexusEstimateStore store, TieredNexusEstimateQuery query) {
        return query.apply(store.list());
    }
}
