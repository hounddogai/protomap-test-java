package com.acme.finance.leasing.lease.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalLeaseMilestoneStores {
    private GlobalLeaseMilestoneStores() {}

    public static GlobalLeaseMilestoneStore newMemoryGlobalLeaseMilestoneStore() {
        return new MemoryGlobalLeaseMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalLeaseMilestoneStore newCachedGlobalLeaseMilestoneStore(GlobalLeaseMilestoneStore inner, int ttl, Clock clock) {
        return new CachedGlobalLeaseMilestoneStore(
                inner,
                Caches.<GlobalLeaseMilestone>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<GlobalLeaseMilestone> findGlobalLeaseMilestones(GlobalLeaseMilestoneStore store, GlobalLeaseMilestoneQuery query) {
        return query.apply(store.list());
    }
}
