package com.acme.finance.closeops.accrual.notice;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AccrualMilestoneStores {
    private AccrualMilestoneStores() {}

    public static AccrualMilestoneStore newMemoryAccrualMilestoneStore() {
        return new MemoryAccrualMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static AccrualMilestoneStore newCachedAccrualMilestoneStore(AccrualMilestoneStore inner, int ttl, Clock clock) {
        return new CachedAccrualMilestoneStore(inner, Caches.<AccrualMilestone>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<AccrualMilestone> findAccrualMilestones(AccrualMilestoneStore store, AccrualMilestoneQuery query) {
        return query.apply(store.list());
    }
}
