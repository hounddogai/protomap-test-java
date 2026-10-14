package com.acme.finance.fpna.scenario.schedule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyScenarioScheduleStores {
    private LegacyScenarioScheduleStores() {}

    public static LegacyScenarioScheduleStore newMemoryLegacyScenarioScheduleStore() {
        return new MemoryLegacyScenarioScheduleStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyScenarioScheduleStore newCachedLegacyScenarioScheduleStore(LegacyScenarioScheduleStore inner, int ttl, Clock clock) {
        return new CachedLegacyScenarioScheduleStore(
                inner,
                Caches.<LegacyScenarioSchedule>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<LegacyScenarioSchedule> findLegacyScenarioSchedules(LegacyScenarioScheduleStore store, LegacyScenarioScheduleQuery query) {
        return query.apply(store.list());
    }
}
