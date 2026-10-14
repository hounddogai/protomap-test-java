package com.acme.finance.taxops.nexus.adjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalNexusCycleStores {
    private SeasonalNexusCycleStores() {}

    public static SeasonalNexusCycleStore newMemorySeasonalNexusCycleStore() {
        return new MemorySeasonalNexusCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalNexusCycleStore newCachedSeasonalNexusCycleStore(SeasonalNexusCycleStore inner, int ttl, Clock clock) {
        return new CachedSeasonalNexusCycleStore(inner, Caches.<SeasonalNexusCycle>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<SeasonalNexusCycle> findSeasonalNexusCycles(SeasonalNexusCycleStore store, SeasonalNexusCycleQuery query) {
        return query.apply(store.list());
    }
}
