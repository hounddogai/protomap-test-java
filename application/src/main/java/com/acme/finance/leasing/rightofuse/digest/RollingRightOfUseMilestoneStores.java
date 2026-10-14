package com.acme.finance.leasing.rightofuse.digest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingRightOfUseMilestoneStores {
    private RollingRightOfUseMilestoneStores() {}

    public static RollingRightOfUseMilestoneStore newMemoryRollingRightOfUseMilestoneStore() {
        return new MemoryRollingRightOfUseMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingRightOfUseMilestoneStore newCachedRollingRightOfUseMilestoneStore(RollingRightOfUseMilestoneStore inner, int ttl, Clock clock) {
        return new CachedRollingRightOfUseMilestoneStore(
                inner,
                Caches.<RollingRightOfUseMilestone>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<RollingRightOfUseMilestone> findRollingRightOfUseMilestones(RollingRightOfUseMilestoneStore store, RollingRightOfUseMilestoneQuery query) {
        return query.apply(store.list());
    }
}
