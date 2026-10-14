package com.acme.finance.fpna.scenario.scenarioaudit;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultScenarioScheduleStores {
    private DefaultScenarioScheduleStores() {}

    public static DefaultScenarioScheduleStore newMemoryDefaultScenarioScheduleStore() {
        return new MemoryDefaultScenarioScheduleStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultScenarioScheduleStore newCachedDefaultScenarioScheduleStore(DefaultScenarioScheduleStore inner, int ttl, Clock clock) {
        return new CachedDefaultScenarioScheduleStore(
                inner,
                Caches.<DefaultScenarioSchedule>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<DefaultScenarioSchedule> findDefaultScenarioSchedules(DefaultScenarioScheduleStore store, DefaultScenarioScheduleQuery query) {
        return query.apply(store.list());
    }
}
