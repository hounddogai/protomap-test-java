package com.acme.finance.fpna.headcountplan.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryHeadcountPlanEstimateStores {
    private PrimaryHeadcountPlanEstimateStores() {}

    public static PrimaryHeadcountPlanEstimateStore newMemoryPrimaryHeadcountPlanEstimateStore() {
        return new MemoryPrimaryHeadcountPlanEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryHeadcountPlanEstimateStore newCachedPrimaryHeadcountPlanEstimateStore(PrimaryHeadcountPlanEstimateStore inner, int ttl, Clock clock) {
        return new CachedPrimaryHeadcountPlanEstimateStore(
                inner,
                Caches.<PrimaryHeadcountPlanEstimate>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryHeadcountPlanEstimate> findPrimaryHeadcountPlanEstimates(PrimaryHeadcountPlanEstimateStore store, PrimaryHeadcountPlanEstimateQuery query) {
        return query.apply(store.list());
    }
}
