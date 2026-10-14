package com.acme.finance.closeops.periodclose.closewindow;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PeriodCloseMilestoneStores {
    private PeriodCloseMilestoneStores() {}

    public static PeriodCloseMilestoneStore newMemoryPeriodCloseMilestoneStore() {
        return new MemoryPeriodCloseMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static PeriodCloseMilestoneStore newCachedPeriodCloseMilestoneStore(PeriodCloseMilestoneStore inner, int ttl, Clock clock) {
        return new CachedPeriodCloseMilestoneStore(
                inner,
                Caches.<PeriodCloseMilestone>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PeriodCloseMilestone> findPeriodCloseMilestones(PeriodCloseMilestoneStore store, PeriodCloseMilestoneQuery query) {
        return query.apply(store.list());
    }
}
