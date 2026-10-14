package com.acme.finance.fpna.scenario.schedule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScenarioMetricStores {
    private ScenarioMetricStores() {}

    public static ScenarioMetricStore newMemoryScenarioMetricStore() {
        return new MemoryScenarioMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScenarioMetricStore newCachedScenarioMetricStore(ScenarioMetricStore inner, int ttl, Clock clock) {
        return new CachedScenarioMetricStore(inner, Caches.<ScenarioMetric>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ScenarioMetric> findScenarioMetrics(ScenarioMetricStore store, ScenarioMetricQuery query) {
        return query.apply(store.list());
    }
}
