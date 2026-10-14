package com.acme.finance.fpna.headcountplan.batch;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveHeadcountPlanBatchStores {
    private AdaptiveHeadcountPlanBatchStores() {}

    public static AdaptiveHeadcountPlanBatchStore newMemoryAdaptiveHeadcountPlanBatchStore() {
        return new MemoryAdaptiveHeadcountPlanBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveHeadcountPlanBatchStore newCachedAdaptiveHeadcountPlanBatchStore(AdaptiveHeadcountPlanBatchStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveHeadcountPlanBatchStore(
                inner,
                Caches.<AdaptiveHeadcountPlanBatch>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveHeadcountPlanBatch> findAdaptiveHeadcountPlanBatches(AdaptiveHeadcountPlanBatchStore store, AdaptiveHeadcountPlanBatchQuery query) {
        return query.apply(store.list());
    }
}
