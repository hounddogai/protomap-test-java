package com.acme.finance.fpna.variance.variancemanifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VarianceScheduleStores {
    private VarianceScheduleStores() {}

    public static VarianceScheduleStore newMemoryVarianceScheduleStore() {
        return new MemoryVarianceScheduleStore(new HashMap<>(), new ArrayList<>());
    }

    public static VarianceScheduleStore newCachedVarianceScheduleStore(VarianceScheduleStore inner, int ttl, Clock clock) {
        return new CachedVarianceScheduleStore(inner, Caches.<VarianceSchedule>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<VarianceSchedule> findVarianceSchedules(VarianceScheduleStore store, VarianceScheduleQuery query) {
        return query.apply(store.list());
    }
}
