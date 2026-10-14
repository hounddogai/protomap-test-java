package com.acme.finance.leasing.lease.notice;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LeaseMilestoneStores {
    private LeaseMilestoneStores() {}

    public static LeaseMilestoneStore newMemoryLeaseMilestoneStore() {
        return new MemoryLeaseMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static LeaseMilestoneStore newCachedLeaseMilestoneStore(LeaseMilestoneStore inner, int ttl, Clock clock) {
        return new CachedLeaseMilestoneStore(inner, Caches.<LeaseMilestone>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<LeaseMilestone> findLeaseMilestones(LeaseMilestoneStore store, LeaseMilestoneQuery query) {
        return query.apply(store.list());
    }
}
