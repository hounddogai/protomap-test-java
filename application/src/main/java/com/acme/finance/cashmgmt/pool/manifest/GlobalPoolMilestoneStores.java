package com.acme.finance.cashmgmt.pool.manifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalPoolMilestoneStores {
    private GlobalPoolMilestoneStores() {}

    public static GlobalPoolMilestoneStore newMemoryGlobalPoolMilestoneStore() {
        return new MemoryGlobalPoolMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalPoolMilestoneStore newCachedGlobalPoolMilestoneStore(GlobalPoolMilestoneStore inner, int ttl, Clock clock) {
        return new CachedGlobalPoolMilestoneStore(
                inner,
                Caches.<GlobalPoolMilestone>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<GlobalPoolMilestone> findGlobalPoolMilestones(GlobalPoolMilestoneStore store, GlobalPoolMilestoneQuery query) {
        return query.apply(store.list());
    }
}
