package com.acme.finance.fpna.scenario.slot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalScenarioSlotStores {
    private SeasonalScenarioSlotStores() {}

    public static SeasonalScenarioSlotStore newMemorySeasonalScenarioSlotStore() {
        return new MemorySeasonalScenarioSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalScenarioSlotStore newCachedSeasonalScenarioSlotStore(SeasonalScenarioSlotStore inner, int ttl, Clock clock) {
        return new CachedSeasonalScenarioSlotStore(
                inner,
                Caches.<SeasonalScenarioSlot>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalScenarioSlot> findSeasonalScenarioSlots(SeasonalScenarioSlotStore store, SeasonalScenarioSlotQuery query) {
        return query.apply(store.list());
    }
}
