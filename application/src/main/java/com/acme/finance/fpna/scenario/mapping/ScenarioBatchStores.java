package com.acme.finance.fpna.scenario.mapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScenarioBatchStores {
    private ScenarioBatchStores() {}

    public static ScenarioBatchStore newMemoryScenarioBatchStore() {
        return new MemoryScenarioBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScenarioBatchStore newCachedScenarioBatchStore(ScenarioBatchStore inner, int ttl, Clock clock) {
        return new CachedScenarioBatchStore(inner, Caches.<ScenarioBatch>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<ScenarioBatch> findScenarioBatches(ScenarioBatchStore store, ScenarioBatchQuery query) {
        return query.apply(store.list());
    }
}
