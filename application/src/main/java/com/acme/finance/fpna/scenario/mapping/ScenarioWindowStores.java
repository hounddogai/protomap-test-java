package com.acme.finance.fpna.scenario.mapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScenarioWindowStores {
    private ScenarioWindowStores() {}

    public static ScenarioWindowStore newMemoryScenarioWindowStore() {
        return new MemoryScenarioWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScenarioWindowStore newCachedScenarioWindowStore(ScenarioWindowStore inner, int ttl, Clock clock) {
        return new CachedScenarioWindowStore(inner, Caches.<ScenarioWindow>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<ScenarioWindow> findScenarioWindows(ScenarioWindowStore store, ScenarioWindowQuery query) {
        return query.apply(store.list());
    }
}
