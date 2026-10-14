package com.acme.finance.fpna.scenario.mapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScenarioSlotStores {
    private ScenarioSlotStores() {}

    public static ScenarioSlotStore newMemoryScenarioSlotStore() {
        return new MemoryScenarioSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScenarioSlotStore newCachedScenarioSlotStore(ScenarioSlotStore inner, int ttl, Clock clock) {
        return new CachedScenarioSlotStore(inner, Caches.<ScenarioSlot>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ScenarioSlot> findScenarioSlots(ScenarioSlotStore store, ScenarioSlotQuery query) {
        return query.apply(store.list());
    }
}
