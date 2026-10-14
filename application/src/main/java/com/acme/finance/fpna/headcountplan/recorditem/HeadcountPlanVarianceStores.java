package com.acme.finance.fpna.headcountplan.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class HeadcountPlanVarianceStores {
    private HeadcountPlanVarianceStores() {}

    public static HeadcountPlanVarianceStore newMemoryHeadcountPlanVarianceStore() {
        return new MemoryHeadcountPlanVarianceStore(new HashMap<>(), new ArrayList<>());
    }

    public static HeadcountPlanVarianceStore newCachedHeadcountPlanVarianceStore(HeadcountPlanVarianceStore inner, int ttl, Clock clock) {
        return new CachedHeadcountPlanVarianceStore(
                inner,
                Caches.<HeadcountPlanVariance>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<HeadcountPlanVariance> findHeadcountPlanVariances(HeadcountPlanVarianceStore store, HeadcountPlanVarianceQuery query) {
        return query.apply(store.list());
    }
}
