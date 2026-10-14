package com.acme.finance.cashmgmt.sweep.notice;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalSweepThresholdStores {
    private SeasonalSweepThresholdStores() {}

    public static SeasonalSweepThresholdStore newMemorySeasonalSweepThresholdStore() {
        return new MemorySeasonalSweepThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalSweepThresholdStore newCachedSeasonalSweepThresholdStore(SeasonalSweepThresholdStore inner, int ttl, Clock clock) {
        return new CachedSeasonalSweepThresholdStore(
                inner,
                Caches.<SeasonalSweepThreshold>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalSweepThreshold> findSeasonalSweepThresholds(SeasonalSweepThresholdStore store, SeasonalSweepThresholdQuery query) {
        return query.apply(store.list());
    }
}
