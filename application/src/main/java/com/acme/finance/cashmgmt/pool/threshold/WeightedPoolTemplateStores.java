package com.acme.finance.cashmgmt.pool.threshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedPoolTemplateStores {
    private WeightedPoolTemplateStores() {}

    public static WeightedPoolTemplateStore newMemoryWeightedPoolTemplateStore() {
        return new MemoryWeightedPoolTemplateStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedPoolTemplateStore newCachedWeightedPoolTemplateStore(WeightedPoolTemplateStore inner, int ttl, Clock clock) {
        return new CachedWeightedPoolTemplateStore(
                inner,
                Caches.<WeightedPoolTemplate>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<WeightedPoolTemplate> findWeightedPoolTemplates(WeightedPoolTemplateStore store, WeightedPoolTemplateQuery query) {
        return query.apply(store.list());
    }
}
