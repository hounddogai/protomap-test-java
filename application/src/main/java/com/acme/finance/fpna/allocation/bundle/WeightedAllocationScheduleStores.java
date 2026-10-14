package com.acme.finance.fpna.allocation.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedAllocationScheduleStores {
    private WeightedAllocationScheduleStores() {}

    public static WeightedAllocationScheduleStore newMemoryWeightedAllocationScheduleStore() {
        return new MemoryWeightedAllocationScheduleStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedAllocationScheduleStore newCachedWeightedAllocationScheduleStore(WeightedAllocationScheduleStore inner, int ttl, Clock clock) {
        return new CachedWeightedAllocationScheduleStore(
                inner,
                Caches.<WeightedAllocationSchedule>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<WeightedAllocationSchedule> findWeightedAllocationSchedules(WeightedAllocationScheduleStore store, WeightedAllocationScheduleQuery query) {
        return query.apply(store.list());
    }
}
