package com.acme.finance.revrec.schedule.batch;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduleOverrideStores {
    private ScheduleOverrideStores() {}

    public static ScheduleOverrideStore newMemoryScheduleOverrideStore() {
        return new MemoryScheduleOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduleOverrideStore newCachedScheduleOverrideStore(ScheduleOverrideStore inner, int ttl, Clock clock) {
        return new CachedScheduleOverrideStore(inner, Caches.<ScheduleOverride>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ScheduleOverride> findScheduleOverrides(ScheduleOverrideStore store, ScheduleOverrideQuery query) {
        return query.apply(store.list());
    }
}
