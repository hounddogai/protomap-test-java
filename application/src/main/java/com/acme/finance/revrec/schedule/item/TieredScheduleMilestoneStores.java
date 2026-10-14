package com.acme.finance.revrec.schedule.item;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredScheduleMilestoneStores {
    private TieredScheduleMilestoneStores() {}

    public static TieredScheduleMilestoneStore newMemoryTieredScheduleMilestoneStore() {
        return new MemoryTieredScheduleMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredScheduleMilestoneStore newCachedTieredScheduleMilestoneStore(TieredScheduleMilestoneStore inner, int ttl, Clock clock) {
        return new CachedTieredScheduleMilestoneStore(
                inner,
                Caches.<TieredScheduleMilestone>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<TieredScheduleMilestone> findTieredScheduleMilestones(TieredScheduleMilestoneStore store, TieredScheduleMilestoneQuery query) {
        return query.apply(store.list());
    }
}
