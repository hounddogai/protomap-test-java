package com.acme.finance.leasing.rightofuse.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RightOfUseMilestoneStores {
    private RightOfUseMilestoneStores() {}

    public static RightOfUseMilestoneStore newMemoryRightOfUseMilestoneStore() {
        return new MemoryRightOfUseMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static RightOfUseMilestoneStore newCachedRightOfUseMilestoneStore(RightOfUseMilestoneStore inner, int ttl, Clock clock) {
        return new CachedRightOfUseMilestoneStore(
                inner,
                Caches.<RightOfUseMilestone>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<RightOfUseMilestone> findRightOfUseMilestones(RightOfUseMilestoneStore store, RightOfUseMilestoneQuery query) {
        return query.apply(store.list());
    }
}
