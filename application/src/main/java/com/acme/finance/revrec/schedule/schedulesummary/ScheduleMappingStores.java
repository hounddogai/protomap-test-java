package com.acme.finance.revrec.schedule.schedulesummary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduleMappingStores {
    private ScheduleMappingStores() {}

    public static ScheduleMappingStore newMemoryScheduleMappingStore() {
        return new MemoryScheduleMappingStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduleMappingStore newCachedScheduleMappingStore(ScheduleMappingStore inner, int ttl, Clock clock) {
        return new CachedScheduleMappingStore(inner, Caches.<ScheduleMapping>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<ScheduleMapping> findScheduleMappings(ScheduleMappingStore store, ScheduleMappingQuery query) {
        return query.apply(store.list());
    }
}
