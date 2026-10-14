package com.acme.finance.cashmgmt.sweep.sweepcycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictSweepCycleStores {
    private StrictSweepCycleStores() {}

    public static StrictSweepCycleStore newMemoryStrictSweepCycleStore() {
        return new MemoryStrictSweepCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictSweepCycleStore newCachedStrictSweepCycleStore(StrictSweepCycleStore inner, int ttl, Clock clock) {
        return new CachedStrictSweepCycleStore(inner, Caches.<StrictSweepCycle>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<StrictSweepCycle> findStrictSweepCycles(StrictSweepCycleStore store, StrictSweepCycleQuery query) {
        return query.apply(store.list());
    }
}
