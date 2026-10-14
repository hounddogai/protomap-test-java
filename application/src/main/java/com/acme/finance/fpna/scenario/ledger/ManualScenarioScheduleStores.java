package com.acme.finance.fpna.scenario.ledger;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualScenarioScheduleStores {
    private ManualScenarioScheduleStores() {}

    public static ManualScenarioScheduleStore newMemoryManualScenarioScheduleStore() {
        return new MemoryManualScenarioScheduleStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualScenarioScheduleStore newCachedManualScenarioScheduleStore(ManualScenarioScheduleStore inner, int ttl, Clock clock) {
        return new CachedManualScenarioScheduleStore(
                inner,
                Caches.<ManualScenarioSchedule>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<ManualScenarioSchedule> findManualScenarioSchedules(ManualScenarioScheduleStore store, ManualScenarioScheduleQuery query) {
        return query.apply(store.list());
    }
}
