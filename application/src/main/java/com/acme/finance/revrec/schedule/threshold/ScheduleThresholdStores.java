package com.acme.finance.revrec.schedule.threshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduleThresholdStores {
    private ScheduleThresholdStores() {}

    public static ScheduleThresholdStore newMemoryScheduleThresholdStore() {
        return new MemoryScheduleThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduleThresholdStore newCachedScheduleThresholdStore(ScheduleThresholdStore inner, int ttl, Clock clock) {
        return new CachedScheduleThresholdStore(inner, Caches.<ScheduleThreshold>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<ScheduleThreshold> findScheduleThresholds(ScheduleThresholdStore store, ScheduleThresholdQuery query) {
        return query.apply(store.list());
    }
}
