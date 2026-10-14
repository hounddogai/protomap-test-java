package com.acme.finance.cashmgmt.pool.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PoolMilestoneStores {
    private PoolMilestoneStores() {}

    public static PoolMilestoneStore newMemoryPoolMilestoneStore() {
        return new MemoryPoolMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static PoolMilestoneStore newCachedPoolMilestoneStore(PoolMilestoneStore inner, int ttl, Clock clock) {
        return new CachedPoolMilestoneStore(inner, Caches.<PoolMilestone>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<PoolMilestone> findPoolMilestones(PoolMilestoneStore store, PoolMilestoneQuery query) {
        return query.apply(store.list());
    }
}
