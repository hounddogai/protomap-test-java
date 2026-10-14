package com.acme.finance.fpna.scenario.slot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScenarioThresholdStores {
    private ScenarioThresholdStores() {}

    public static ScenarioThresholdStore newMemoryScenarioThresholdStore() {
        return new MemoryScenarioThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScenarioThresholdStore newCachedScenarioThresholdStore(ScenarioThresholdStore inner, int ttl, Clock clock) {
        return new CachedScenarioThresholdStore(inner, Caches.<ScenarioThreshold>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ScenarioThreshold> findScenarioThresholds(ScenarioThresholdStore store, ScenarioThresholdQuery query) {
        return query.apply(store.list());
    }
}
