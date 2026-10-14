package com.acme.finance.cashmgmt.pool.notice;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedPoolBaselineStores {
    private WeightedPoolBaselineStores() {}

    public static WeightedPoolBaselineStore newMemoryWeightedPoolBaselineStore() {
        return new MemoryWeightedPoolBaselineStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedPoolBaselineStore newCachedWeightedPoolBaselineStore(WeightedPoolBaselineStore inner, int ttl, Clock clock) {
        return new CachedWeightedPoolBaselineStore(
                inner,
                Caches.<WeightedPoolBaseline>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<WeightedPoolBaseline> findWeightedPoolBaselines(WeightedPoolBaselineStore store, WeightedPoolBaselineQuery query) {
        return query.apply(store.list());
    }
}
