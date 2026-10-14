package com.acme.finance.cashmgmt.pool.threshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalPoolThresholdStores {
    private SeasonalPoolThresholdStores() {}

    public static SeasonalPoolThresholdStore newMemorySeasonalPoolThresholdStore() {
        return new MemorySeasonalPoolThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalPoolThresholdStore newCachedSeasonalPoolThresholdStore(SeasonalPoolThresholdStore inner, int ttl, Clock clock) {
        return new CachedSeasonalPoolThresholdStore(
                inner,
                Caches.<SeasonalPoolThreshold>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalPoolThreshold> findSeasonalPoolThresholds(SeasonalPoolThresholdStore store, SeasonalPoolThresholdQuery query) {
        return query.apply(store.list());
    }
}
