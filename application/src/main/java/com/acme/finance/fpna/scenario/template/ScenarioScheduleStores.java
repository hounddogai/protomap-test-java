package com.acme.finance.fpna.scenario.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScenarioScheduleStores {
    private ScenarioScheduleStores() {}

    public static ScenarioScheduleStore newMemoryScenarioScheduleStore() {
        return new MemoryScenarioScheduleStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScenarioScheduleStore newCachedScenarioScheduleStore(ScenarioScheduleStore inner, int ttl, Clock clock) {
        return new CachedScenarioScheduleStore(inner, Caches.<ScenarioSchedule>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ScenarioSchedule> findScenarioSchedules(ScenarioScheduleStore store, ScenarioScheduleQuery query) {
        return query.apply(store.list());
    }
}
