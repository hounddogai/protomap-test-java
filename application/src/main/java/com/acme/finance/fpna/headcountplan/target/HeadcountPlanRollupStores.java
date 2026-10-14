package com.acme.finance.fpna.headcountplan.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class HeadcountPlanRollupStores {
    private HeadcountPlanRollupStores() {}

    public static HeadcountPlanRollupStore newMemoryHeadcountPlanRollupStore() {
        return new MemoryHeadcountPlanRollupStore(new HashMap<>(), new ArrayList<>());
    }

    public static HeadcountPlanRollupStore newCachedHeadcountPlanRollupStore(HeadcountPlanRollupStore inner, int ttl, Clock clock) {
        return new CachedHeadcountPlanRollupStore(inner, Caches.<HeadcountPlanRollup>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<HeadcountPlanRollup> findHeadcountPlanRollups(HeadcountPlanRollupStore store, HeadcountPlanRollupQuery query) {
        return query.apply(store.list());
    }
}
