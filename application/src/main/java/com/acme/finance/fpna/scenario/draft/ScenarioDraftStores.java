package com.acme.finance.fpna.scenario.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScenarioDraftStores {
    private ScenarioDraftStores() {}

    public static ScenarioDraftStore newMemoryScenarioDraftStore() {
        return new MemoryScenarioDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScenarioDraftStore newCachedScenarioDraftStore(ScenarioDraftStore inner, int ttl, Clock clock) {
        return new CachedScenarioDraftStore(inner, Caches.<ScenarioDraft>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<ScenarioDraft> findScenarioDrafts(ScenarioDraftStore store, ScenarioDraftQuery query) {
        return query.apply(store.list());
    }
}
