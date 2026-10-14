package com.acme.finance.fpna.scenario.rollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScenarioExceptionStores {
    private ScenarioExceptionStores() {}

    public static ScenarioExceptionStore newMemoryScenarioExceptionStore() {
        return new MemoryScenarioExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScenarioExceptionStore newCachedScenarioExceptionStore(ScenarioExceptionStore inner, int ttl, Clock clock) {
        return new CachedScenarioExceptionStore(inner, Caches.<ScenarioException>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<ScenarioException> findScenarioExceptions(ScenarioExceptionStore store, ScenarioExceptionQuery query) {
        return query.apply(store.list());
    }
}
