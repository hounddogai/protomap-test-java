package com.acme.finance.fpna.scenario.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScenarioQuotaStores {
    private ScenarioQuotaStores() {}

    public static ScenarioQuotaStore newMemoryScenarioQuotaStore() {
        return new MemoryScenarioQuotaStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScenarioQuotaStore newCachedScenarioQuotaStore(ScenarioQuotaStore inner, int ttl, Clock clock) {
        return new CachedScenarioQuotaStore(inner, Caches.<ScenarioQuota>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<ScenarioQuota> findScenarioQuotas(ScenarioQuotaStore store, ScenarioQuotaQuery query) {
        return query.apply(store.list());
    }
}
