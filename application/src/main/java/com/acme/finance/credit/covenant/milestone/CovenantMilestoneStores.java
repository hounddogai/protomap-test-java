package com.acme.finance.credit.covenant.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CovenantMilestoneStores {
    private CovenantMilestoneStores() {}

    public static CovenantMilestoneStore newMemoryCovenantMilestoneStore() {
        return new MemoryCovenantMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static CovenantMilestoneStore newCachedCovenantMilestoneStore(CovenantMilestoneStore inner, int ttl, Clock clock) {
        return new CachedCovenantMilestoneStore(inner, Caches.<CovenantMilestone>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<CovenantMilestone> findCovenantMilestones(CovenantMilestoneStore store, CovenantMilestoneQuery query) {
        return query.apply(store.list());
    }
}
