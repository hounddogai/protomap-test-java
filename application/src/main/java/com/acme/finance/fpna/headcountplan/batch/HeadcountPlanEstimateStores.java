package com.acme.finance.fpna.headcountplan.batch;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class HeadcountPlanEstimateStores {
    private HeadcountPlanEstimateStores() {}

    public static HeadcountPlanEstimateStore newMemoryHeadcountPlanEstimateStore() {
        return new MemoryHeadcountPlanEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static HeadcountPlanEstimateStore newCachedHeadcountPlanEstimateStore(HeadcountPlanEstimateStore inner, int ttl, Clock clock) {
        return new CachedHeadcountPlanEstimateStore(
                inner,
                Caches.<HeadcountPlanEstimate>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<HeadcountPlanEstimate> findHeadcountPlanEstimates(HeadcountPlanEstimateStore store, HeadcountPlanEstimateQuery query) {
        return query.apply(store.list());
    }
}
