package com.acme.finance.leasing.renewal.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RenewalMilestoneStores {
    private RenewalMilestoneStores() {}

    public static RenewalMilestoneStore newMemoryRenewalMilestoneStore() {
        return new MemoryRenewalMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static RenewalMilestoneStore newCachedRenewalMilestoneStore(RenewalMilestoneStore inner, int ttl, Clock clock) {
        return new CachedRenewalMilestoneStore(inner, Caches.<RenewalMilestone>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<RenewalMilestone> findRenewalMilestones(RenewalMilestoneStore store, RenewalMilestoneQuery query) {
        return query.apply(store.list());
    }
}
