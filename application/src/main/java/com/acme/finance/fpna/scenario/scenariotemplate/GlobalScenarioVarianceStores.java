package com.acme.finance.fpna.scenario.scenariotemplate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalScenarioVarianceStores {
    private GlobalScenarioVarianceStores() {}

    public static GlobalScenarioVarianceStore newMemoryGlobalScenarioVarianceStore() {
        return new MemoryGlobalScenarioVarianceStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalScenarioVarianceStore newCachedGlobalScenarioVarianceStore(GlobalScenarioVarianceStore inner, int ttl, Clock clock) {
        return new CachedGlobalScenarioVarianceStore(
                inner,
                Caches.<GlobalScenarioVariance>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<GlobalScenarioVariance> findGlobalScenarioVariances(GlobalScenarioVarianceStore store, GlobalScenarioVarianceQuery query) {
        return query.apply(store.list());
    }
}
