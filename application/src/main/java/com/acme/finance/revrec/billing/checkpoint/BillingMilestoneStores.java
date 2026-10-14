package com.acme.finance.revrec.billing.checkpoint;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BillingMilestoneStores {
    private BillingMilestoneStores() {}

    public static BillingMilestoneStore newMemoryBillingMilestoneStore() {
        return new MemoryBillingMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static BillingMilestoneStore newCachedBillingMilestoneStore(BillingMilestoneStore inner, int ttl, Clock clock) {
        return new CachedBillingMilestoneStore(inner, Caches.<BillingMilestone>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<BillingMilestone> findBillingMilestones(BillingMilestoneStore store, BillingMilestoneQuery query) {
        return query.apply(store.list());
    }
}
