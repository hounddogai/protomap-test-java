package com.acme.finance.fpna.driver.snapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalDriverMilestoneStores {
    private GlobalDriverMilestoneStores() {}

    public static GlobalDriverMilestoneStore newMemoryGlobalDriverMilestoneStore() {
        return new MemoryGlobalDriverMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalDriverMilestoneStore newCachedGlobalDriverMilestoneStore(GlobalDriverMilestoneStore inner, int ttl, Clock clock) {
        return new CachedGlobalDriverMilestoneStore(
                inner,
                Caches.<GlobalDriverMilestone>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<GlobalDriverMilestone> findGlobalDriverMilestones(GlobalDriverMilestoneStore store, GlobalDriverMilestoneQuery query) {
        return query.apply(store.list());
    }
}
