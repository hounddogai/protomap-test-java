package com.acme.finance.fpna.scenario.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScenarioBudgetStores {
    private ScenarioBudgetStores() {}

    public static ScenarioBudgetStore newMemoryScenarioBudgetStore() {
        return new MemoryScenarioBudgetStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScenarioBudgetStore newCachedScenarioBudgetStore(ScenarioBudgetStore inner, int ttl, Clock clock) {
        return new CachedScenarioBudgetStore(inner, Caches.<ScenarioBudget>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<ScenarioBudget> findScenarioBudgets(ScenarioBudgetStore store, ScenarioBudgetQuery query) {
        return query.apply(store.list());
    }
}
