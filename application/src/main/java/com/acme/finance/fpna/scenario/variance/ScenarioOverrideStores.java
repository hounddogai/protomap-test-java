package com.acme.finance.fpna.scenario.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScenarioOverrideStores {
    private ScenarioOverrideStores() {}

    public static ScenarioOverrideStore newMemoryScenarioOverrideStore() {
        return new MemoryScenarioOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScenarioOverrideStore newCachedScenarioOverrideStore(ScenarioOverrideStore inner, int ttl, Clock clock) {
        return new CachedScenarioOverrideStore(inner, Caches.<ScenarioOverride>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<ScenarioOverride> findScenarioOverrides(ScenarioOverrideStore store, ScenarioOverrideQuery query) {
        return query.apply(store.list());
    }
}
