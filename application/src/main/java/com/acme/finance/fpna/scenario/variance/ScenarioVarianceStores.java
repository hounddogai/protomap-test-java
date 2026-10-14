package com.acme.finance.fpna.scenario.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScenarioVarianceStores {
    private ScenarioVarianceStores() {}

    public static ScenarioVarianceStore newMemoryScenarioVarianceStore() {
        return new MemoryScenarioVarianceStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScenarioVarianceStore newCachedScenarioVarianceStore(ScenarioVarianceStore inner, int ttl, Clock clock) {
        return new CachedScenarioVarianceStore(inner, Caches.<ScenarioVariance>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<ScenarioVariance> findScenarioVariances(ScenarioVarianceStore store, ScenarioVarianceQuery query) {
        return query.apply(store.list());
    }
}
