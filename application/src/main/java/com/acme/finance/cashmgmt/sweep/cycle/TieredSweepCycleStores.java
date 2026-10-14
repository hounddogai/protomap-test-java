package com.acme.finance.cashmgmt.sweep.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredSweepCycleStores {
    private TieredSweepCycleStores() {}

    public static TieredSweepCycleStore newMemoryTieredSweepCycleStore() {
        return new MemoryTieredSweepCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredSweepCycleStore newCachedTieredSweepCycleStore(TieredSweepCycleStore inner, int ttl, Clock clock) {
        return new CachedTieredSweepCycleStore(inner, Caches.<TieredSweepCycle>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<TieredSweepCycle> findTieredSweepCycles(TieredSweepCycleStore store, TieredSweepCycleQuery query) {
        return query.apply(store.list());
    }
}
