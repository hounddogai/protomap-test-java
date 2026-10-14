package com.acme.finance.revrec.schedule.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SchedulePlanStores {
    private SchedulePlanStores() {}

    public static SchedulePlanStore newMemorySchedulePlanStore() {
        return new MemorySchedulePlanStore(new HashMap<>(), new ArrayList<>());
    }

    public static SchedulePlanStore newCachedSchedulePlanStore(SchedulePlanStore inner, int ttl, Clock clock) {
        return new CachedSchedulePlanStore(inner, Caches.<SchedulePlan>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<SchedulePlan> findSchedulePlans(SchedulePlanStore store, SchedulePlanQuery query) {
        return query.apply(store.list());
    }
}
