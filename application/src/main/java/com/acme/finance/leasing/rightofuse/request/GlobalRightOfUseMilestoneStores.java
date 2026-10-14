package com.acme.finance.leasing.rightofuse.request;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalRightOfUseMilestoneStores {
    private GlobalRightOfUseMilestoneStores() {}

    public static GlobalRightOfUseMilestoneStore newMemoryGlobalRightOfUseMilestoneStore() {
        return new MemoryGlobalRightOfUseMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalRightOfUseMilestoneStore newCachedGlobalRightOfUseMilestoneStore(GlobalRightOfUseMilestoneStore inner, int ttl, Clock clock) {
        return new CachedGlobalRightOfUseMilestoneStore(
                inner,
                Caches.<GlobalRightOfUseMilestone>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<GlobalRightOfUseMilestone> findGlobalRightOfUseMilestones(GlobalRightOfUseMilestoneStore store, GlobalRightOfUseMilestoneQuery query) {
        return query.apply(store.list());
    }
}
