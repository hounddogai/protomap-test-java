package com.acme.finance.fpna.scenario.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScenarioBaselineStores {
    private ScenarioBaselineStores() {}

    public static ScenarioBaselineStore newMemoryScenarioBaselineStore() {
        return new MemoryScenarioBaselineStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScenarioBaselineStore newCachedScenarioBaselineStore(ScenarioBaselineStore inner, int ttl, Clock clock) {
        return new CachedScenarioBaselineStore(inner, Caches.<ScenarioBaseline>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<ScenarioBaseline> findScenarioBaselines(ScenarioBaselineStore store, ScenarioBaselineQuery query) {
        return query.apply(store.list());
    }
}
