package com.acme.finance.revrec.schedule.schedulenotice;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultScheduleMilestoneStores {
    private DefaultScheduleMilestoneStores() {}

    public static DefaultScheduleMilestoneStore newMemoryDefaultScheduleMilestoneStore() {
        return new MemoryDefaultScheduleMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultScheduleMilestoneStore newCachedDefaultScheduleMilestoneStore(DefaultScheduleMilestoneStore inner, int ttl, Clock clock) {
        return new CachedDefaultScheduleMilestoneStore(
                inner,
                Caches.<DefaultScheduleMilestone>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<DefaultScheduleMilestone> findDefaultScheduleMilestones(DefaultScheduleMilestoneStore store, DefaultScheduleMilestoneQuery query) {
        return query.apply(store.list());
    }
}
