package com.acme.finance.revrec.schedule.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedSchedulePlanStores {
    private WeightedSchedulePlanStores() {}

    public static WeightedSchedulePlanStore newMemoryWeightedSchedulePlanStore() {
        return new MemoryWeightedSchedulePlanStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedSchedulePlanStore newCachedWeightedSchedulePlanStore(WeightedSchedulePlanStore inner, int ttl, Clock clock) {
        return new CachedWeightedSchedulePlanStore(
                inner,
                Caches.<WeightedSchedulePlan>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<WeightedSchedulePlan> findWeightedSchedulePlans(WeightedSchedulePlanStore store, WeightedSchedulePlanQuery query) {
        return query.apply(store.list());
    }
}
