package com.acme.finance.taxops.nexus.nexusestimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalNexusEstimateStores {
    private SeasonalNexusEstimateStores() {}

    public static SeasonalNexusEstimateStore newMemorySeasonalNexusEstimateStore() {
        return new MemorySeasonalNexusEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalNexusEstimateStore newCachedSeasonalNexusEstimateStore(SeasonalNexusEstimateStore inner, int ttl, Clock clock) {
        return new CachedSeasonalNexusEstimateStore(
                inner,
                Caches.<SeasonalNexusEstimate>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalNexusEstimate> findSeasonalNexusEstimates(SeasonalNexusEstimateStore store, SeasonalNexusEstimateQuery query) {
        return query.apply(store.list());
    }
}
