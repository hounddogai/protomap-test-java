package com.acme.finance.revrec.schedule.threshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduleMilestoneStores {
    private ScheduleMilestoneStores() {}

    public static ScheduleMilestoneStore newMemoryScheduleMilestoneStore() {
        return new MemoryScheduleMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduleMilestoneStore newCachedScheduleMilestoneStore(ScheduleMilestoneStore inner, int ttl, Clock clock) {
        return new CachedScheduleMilestoneStore(inner, Caches.<ScheduleMilestone>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ScheduleMilestone> findScheduleMilestones(ScheduleMilestoneStore store, ScheduleMilestoneQuery query) {
        return query.apply(store.list());
    }
}
