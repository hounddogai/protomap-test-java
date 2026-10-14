package com.acme.finance.investor.nav.threshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedNavThresholdStores {
    private WeightedNavThresholdStores() {}

    public static WeightedNavThresholdStore newMemoryWeightedNavThresholdStore() {
        return new MemoryWeightedNavThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedNavThresholdStore newCachedWeightedNavThresholdStore(WeightedNavThresholdStore inner, int ttl, Clock clock) {
        return new CachedWeightedNavThresholdStore(
                inner,
                Caches.<WeightedNavThreshold>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<WeightedNavThreshold> findWeightedNavThresholds(WeightedNavThresholdStore store, WeightedNavThresholdQuery query) {
        return query.apply(store.list());
    }
}
