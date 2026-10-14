package com.acme.finance.fpna.scenario.rollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScenarioGroupStores {
    private ScenarioGroupStores() {}

    public static ScenarioGroupStore newMemoryScenarioGroupStore() {
        return new MemoryScenarioGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScenarioGroupStore newCachedScenarioGroupStore(ScenarioGroupStore inner, int ttl, Clock clock) {
        return new CachedScenarioGroupStore(inner, Caches.<ScenarioGroup>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<ScenarioGroup> findScenarioGroups(ScenarioGroupStore store, ScenarioGroupQuery query) {
        return query.apply(store.list());
    }
}
