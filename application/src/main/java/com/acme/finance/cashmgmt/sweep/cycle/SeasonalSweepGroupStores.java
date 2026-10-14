package com.acme.finance.cashmgmt.sweep.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalSweepGroupStores {
    private SeasonalSweepGroupStores() {}

    public static SeasonalSweepGroupStore newMemorySeasonalSweepGroupStore() {
        return new MemorySeasonalSweepGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalSweepGroupStore newCachedSeasonalSweepGroupStore(SeasonalSweepGroupStore inner, int ttl, Clock clock) {
        return new CachedSeasonalSweepGroupStore(inner, Caches.<SeasonalSweepGroup>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<SeasonalSweepGroup> findSeasonalSweepGroups(SeasonalSweepGroupStore store, SeasonalSweepGroupQuery query) {
        return query.apply(store.list());
    }
}
