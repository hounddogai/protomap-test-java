package com.acme.finance.fpna.variance.request;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VarianceMilestoneStores {
    private VarianceMilestoneStores() {}

    public static VarianceMilestoneStore newMemoryVarianceMilestoneStore() {
        return new MemoryVarianceMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static VarianceMilestoneStore newCachedVarianceMilestoneStore(VarianceMilestoneStore inner, int ttl, Clock clock) {
        return new CachedVarianceMilestoneStore(inner, Caches.<VarianceMilestone>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<VarianceMilestone> findVarianceMilestones(VarianceMilestoneStore store, VarianceMilestoneQuery query) {
        return query.apply(store.list());
    }
}
