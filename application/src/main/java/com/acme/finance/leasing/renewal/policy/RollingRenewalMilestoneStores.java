package com.acme.finance.leasing.renewal.policy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingRenewalMilestoneStores {
    private RollingRenewalMilestoneStores() {}

    public static RollingRenewalMilestoneStore newMemoryRollingRenewalMilestoneStore() {
        return new MemoryRollingRenewalMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingRenewalMilestoneStore newCachedRollingRenewalMilestoneStore(RollingRenewalMilestoneStore inner, int ttl, Clock clock) {
        return new CachedRollingRenewalMilestoneStore(
                inner,
                Caches.<RollingRenewalMilestone>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<RollingRenewalMilestone> findRollingRenewalMilestones(RollingRenewalMilestoneStore store, RollingRenewalMilestoneQuery query) {
        return query.apply(store.list());
    }
}
