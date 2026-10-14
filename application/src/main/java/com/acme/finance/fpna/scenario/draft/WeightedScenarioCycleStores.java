package com.acme.finance.fpna.scenario.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedScenarioCycleStores {
    private WeightedScenarioCycleStores() {}

    public static WeightedScenarioCycleStore newMemoryWeightedScenarioCycleStore() {
        return new MemoryWeightedScenarioCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedScenarioCycleStore newCachedWeightedScenarioCycleStore(WeightedScenarioCycleStore inner, int ttl, Clock clock) {
        return new CachedWeightedScenarioCycleStore(
                inner,
                Caches.<WeightedScenarioCycle>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<WeightedScenarioCycle> findWeightedScenarioCycles(WeightedScenarioCycleStore store, WeightedScenarioCycleQuery query) {
        return query.apply(store.list());
    }
}
