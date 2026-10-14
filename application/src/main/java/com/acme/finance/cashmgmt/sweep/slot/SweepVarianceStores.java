package com.acme.finance.cashmgmt.sweep.slot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SweepVarianceStores {
    private SweepVarianceStores() {}

    public static SweepVarianceStore newMemorySweepVarianceStore() {
        return new MemorySweepVarianceStore(new HashMap<>(), new ArrayList<>());
    }

    public static SweepVarianceStore newCachedSweepVarianceStore(SweepVarianceStore inner, int ttl, Clock clock) {
        return new CachedSweepVarianceStore(inner, Caches.<SweepVariance>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<SweepVariance> findSweepVariances(SweepVarianceStore store, SweepVarianceQuery query) {
        return query.apply(store.list());
    }
}
