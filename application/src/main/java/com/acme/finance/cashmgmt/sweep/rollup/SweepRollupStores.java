package com.acme.finance.cashmgmt.sweep.rollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SweepRollupStores {
    private SweepRollupStores() {}

    public static SweepRollupStore newMemorySweepRollupStore() {
        return new MemorySweepRollupStore(new HashMap<>(), new ArrayList<>());
    }

    public static SweepRollupStore newCachedSweepRollupStore(SweepRollupStore inner, int ttl, Clock clock) {
        return new CachedSweepRollupStore(inner, Caches.<SweepRollup>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<SweepRollup> findSweepRollups(SweepRollupStore store, SweepRollupQuery query) {
        return query.apply(store.list());
    }
}
