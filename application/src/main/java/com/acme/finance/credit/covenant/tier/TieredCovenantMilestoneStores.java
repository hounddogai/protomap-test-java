package com.acme.finance.credit.covenant.tier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredCovenantMilestoneStores {
    private TieredCovenantMilestoneStores() {}

    public static TieredCovenantMilestoneStore newMemoryTieredCovenantMilestoneStore() {
        return new MemoryTieredCovenantMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredCovenantMilestoneStore newCachedTieredCovenantMilestoneStore(TieredCovenantMilestoneStore inner, int ttl, Clock clock) {
        return new CachedTieredCovenantMilestoneStore(
                inner,
                Caches.<TieredCovenantMilestone>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<TieredCovenantMilestone> findTieredCovenantMilestones(TieredCovenantMilestoneStore store, TieredCovenantMilestoneQuery query) {
        return query.apply(store.list());
    }
}
