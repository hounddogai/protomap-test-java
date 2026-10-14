package com.acme.finance.investor.nav.navoverride;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalNavMappingStores {
    private SeasonalNavMappingStores() {}

    public static SeasonalNavMappingStore newMemorySeasonalNavMappingStore() {
        return new MemorySeasonalNavMappingStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalNavMappingStore newCachedSeasonalNavMappingStore(SeasonalNavMappingStore inner, int ttl, Clock clock) {
        return new CachedSeasonalNavMappingStore(inner, Caches.<SeasonalNavMapping>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<SeasonalNavMapping> findSeasonalNavMappings(SeasonalNavMappingStore store, SeasonalNavMappingQuery query) {
        return query.apply(store.list());
    }
}
