package com.acme.finance.fpna.headcountplan.adjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class HeadcountPlanAdjustmentStores {
    private HeadcountPlanAdjustmentStores() {}

    public static HeadcountPlanAdjustmentStore newMemoryHeadcountPlanAdjustmentStore() {
        return new MemoryHeadcountPlanAdjustmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static HeadcountPlanAdjustmentStore newCachedHeadcountPlanAdjustmentStore(HeadcountPlanAdjustmentStore inner, int ttl, Clock clock) {
        return new CachedHeadcountPlanAdjustmentStore(
                inner,
                Caches.<HeadcountPlanAdjustment>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<HeadcountPlanAdjustment> findHeadcountPlanAdjustments(HeadcountPlanAdjustmentStore store, HeadcountPlanAdjustmentQuery query) {
        return query.apply(store.list());
    }
}
