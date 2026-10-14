package com.acme.finance.fpna.scenario.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScenarioSummaryStores {
    private ScenarioSummaryStores() {}

    public static ScenarioSummaryStore newMemoryScenarioSummaryStore() {
        return new MemoryScenarioSummaryStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScenarioSummaryStore newCachedScenarioSummaryStore(ScenarioSummaryStore inner, int ttl, Clock clock) {
        return new CachedScenarioSummaryStore(inner, Caches.<ScenarioSummary>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<ScenarioSummary> findScenarioSummaries(ScenarioSummaryStore store, ScenarioSummaryQuery query) {
        return query.apply(store.list());
    }
}
