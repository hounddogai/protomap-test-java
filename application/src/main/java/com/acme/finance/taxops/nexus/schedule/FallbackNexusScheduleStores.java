package com.acme.finance.taxops.nexus.schedule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackNexusScheduleStores {
    private FallbackNexusScheduleStores() {}

    public static FallbackNexusScheduleStore newMemoryFallbackNexusScheduleStore() {
        return new MemoryFallbackNexusScheduleStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackNexusScheduleStore newCachedFallbackNexusScheduleStore(FallbackNexusScheduleStore inner, int ttl, Clock clock) {
        return new CachedFallbackNexusScheduleStore(
                inner,
                Caches.<FallbackNexusSchedule>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<FallbackNexusSchedule> findFallbackNexusSchedules(FallbackNexusScheduleStore store, FallbackNexusScheduleQuery query) {
        return query.apply(store.list());
    }
}
