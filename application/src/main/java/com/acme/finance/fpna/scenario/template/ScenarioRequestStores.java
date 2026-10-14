package com.acme.finance.fpna.scenario.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScenarioRequestStores {
    private ScenarioRequestStores() {}

    public static ScenarioRequestStore newMemoryScenarioRequestStore() {
        return new MemoryScenarioRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScenarioRequestStore newCachedScenarioRequestStore(ScenarioRequestStore inner, int ttl, Clock clock) {
        return new CachedScenarioRequestStore(inner, Caches.<ScenarioRequest>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<ScenarioRequest> findScenarioRequests(ScenarioRequestStore store, ScenarioRequestQuery query) {
        return query.apply(store.list());
    }
}
