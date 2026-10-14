package com.acme.finance.fpna.scenario.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScenarioBundleStores {
    private ScenarioBundleStores() {}

    public static ScenarioBundleStore newMemoryScenarioBundleStore() {
        return new MemoryScenarioBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScenarioBundleStore newCachedScenarioBundleStore(ScenarioBundleStore inner, int ttl, Clock clock) {
        return new CachedScenarioBundleStore(inner, Caches.<ScenarioBundle>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ScenarioBundle> findScenarioBundles(ScenarioBundleStore store, ScenarioBundleQuery query) {
        return query.apply(store.list());
    }
}
