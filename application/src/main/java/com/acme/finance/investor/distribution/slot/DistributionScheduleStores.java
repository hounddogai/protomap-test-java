package com.acme.finance.investor.distribution.slot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DistributionScheduleStores {
    private DistributionScheduleStores() {}

    public static DistributionScheduleStore newMemoryDistributionScheduleStore() {
        return new MemoryDistributionScheduleStore(new HashMap<>(), new ArrayList<>());
    }

    public static DistributionScheduleStore newCachedDistributionScheduleStore(DistributionScheduleStore inner, int ttl, Clock clock) {
        return new CachedDistributionScheduleStore(
                inner,
                Caches.<DistributionSchedule>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<DistributionSchedule> findDistributionSchedules(DistributionScheduleStore store, DistributionScheduleQuery query) {
        return query.apply(store.list());
    }
}
