package com.acme.finance.fpna.scenario.notice;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScenarioTierStores {
    private ScenarioTierStores() {}

    public static ScenarioTierStore newMemoryScenarioTierStore() {
        return new MemoryScenarioTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScenarioTierStore newCachedScenarioTierStore(ScenarioTierStore inner, int ttl, Clock clock) {
        return new CachedScenarioTierStore(inner, Caches.<ScenarioTier>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<ScenarioTier> findScenarioTiers(ScenarioTierStore store, ScenarioTierQuery query) {
        return query.apply(store.list());
    }
}
