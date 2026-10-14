package com.acme.finance.taxops.nexus.score;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualNexusScheduleStores {
    private ManualNexusScheduleStores() {}

    public static ManualNexusScheduleStore newMemoryManualNexusScheduleStore() {
        return new MemoryManualNexusScheduleStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualNexusScheduleStore newCachedManualNexusScheduleStore(ManualNexusScheduleStore inner, int ttl, Clock clock) {
        return new CachedManualNexusScheduleStore(
                inner,
                Caches.<ManualNexusSchedule>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<ManualNexusSchedule> findManualNexusSchedules(ManualNexusScheduleStore store, ManualNexusScheduleQuery query) {
        return query.apply(store.list());
    }
}
