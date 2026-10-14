package com.acme.finance.revrec.schedule.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultScheduleVarianceStores {
    private DefaultScheduleVarianceStores() {}

    public static DefaultScheduleVarianceStore newMemoryDefaultScheduleVarianceStore() {
        return new MemoryDefaultScheduleVarianceStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultScheduleVarianceStore newCachedDefaultScheduleVarianceStore(DefaultScheduleVarianceStore inner, int ttl, Clock clock) {
        return new CachedDefaultScheduleVarianceStore(
                inner,
                Caches.<DefaultScheduleVariance>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<DefaultScheduleVariance> findDefaultScheduleVariances(DefaultScheduleVarianceStore store, DefaultScheduleVarianceQuery query) {
        return query.apply(store.list());
    }
}
