package com.acme.finance.leasing.lease.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictLeaseMilestoneStores {
    private StrictLeaseMilestoneStores() {}

    public static StrictLeaseMilestoneStore newMemoryStrictLeaseMilestoneStore() {
        return new MemoryStrictLeaseMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictLeaseMilestoneStore newCachedStrictLeaseMilestoneStore(StrictLeaseMilestoneStore inner, int ttl, Clock clock) {
        return new CachedStrictLeaseMilestoneStore(
                inner,
                Caches.<StrictLeaseMilestone>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<StrictLeaseMilestone> findStrictLeaseMilestones(StrictLeaseMilestoneStore store, StrictLeaseMilestoneQuery query) {
        return query.apply(store.list());
    }
}
