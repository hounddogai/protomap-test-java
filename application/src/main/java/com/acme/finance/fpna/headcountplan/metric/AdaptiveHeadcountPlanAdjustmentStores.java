package com.acme.finance.fpna.headcountplan.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveHeadcountPlanAdjustmentStores {
    private AdaptiveHeadcountPlanAdjustmentStores() {}

    public static AdaptiveHeadcountPlanAdjustmentStore newMemoryAdaptiveHeadcountPlanAdjustmentStore() {
        return new MemoryAdaptiveHeadcountPlanAdjustmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveHeadcountPlanAdjustmentStore newCachedAdaptiveHeadcountPlanAdjustmentStore(AdaptiveHeadcountPlanAdjustmentStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveHeadcountPlanAdjustmentStore(
                inner,
                Caches.<AdaptiveHeadcountPlanAdjustment>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveHeadcountPlanAdjustment> findAdaptiveHeadcountPlanAdjustments(AdaptiveHeadcountPlanAdjustmentStore store, AdaptiveHeadcountPlanAdjustmentQuery query) {
        return query.apply(store.list());
    }
}
