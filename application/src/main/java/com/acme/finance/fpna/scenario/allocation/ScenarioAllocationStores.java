package com.acme.finance.fpna.scenario.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScenarioAllocationStores {
    private ScenarioAllocationStores() {}

    public static ScenarioAllocationStore newMemoryScenarioAllocationStore() {
        return new MemoryScenarioAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScenarioAllocationStore newCachedScenarioAllocationStore(ScenarioAllocationStore inner, int ttl, Clock clock) {
        return new CachedScenarioAllocationStore(inner, Caches.<ScenarioAllocation>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<ScenarioAllocation> findScenarioAllocations(ScenarioAllocationStore store, ScenarioAllocationQuery query) {
        return query.apply(store.list());
    }
}
