package com.acme.finance.fpna.scenario.slot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScenarioCycleStores {
    private ScenarioCycleStores() {}

    public static ScenarioCycleStore newMemoryScenarioCycleStore() {
        return new MemoryScenarioCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScenarioCycleStore newCachedScenarioCycleStore(ScenarioCycleStore inner, int ttl, Clock clock) {
        return new CachedScenarioCycleStore(inner, Caches.<ScenarioCycle>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<ScenarioCycle> findScenarioCycles(ScenarioCycleStore store, ScenarioCycleQuery query) {
        return query.apply(store.list());
    }
}
