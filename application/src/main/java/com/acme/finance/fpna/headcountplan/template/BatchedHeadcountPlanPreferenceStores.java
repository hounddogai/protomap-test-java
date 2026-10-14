package com.acme.finance.fpna.headcountplan.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedHeadcountPlanPreferenceStores {
    private BatchedHeadcountPlanPreferenceStores() {}

    public static BatchedHeadcountPlanPreferenceStore newMemoryBatchedHeadcountPlanPreferenceStore() {
        return new MemoryBatchedHeadcountPlanPreferenceStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedHeadcountPlanPreferenceStore newCachedBatchedHeadcountPlanPreferenceStore(BatchedHeadcountPlanPreferenceStore inner, int ttl, Clock clock) {
        return new CachedBatchedHeadcountPlanPreferenceStore(
                inner,
                Caches.<BatchedHeadcountPlanPreference>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<BatchedHeadcountPlanPreference> findBatchedHeadcountPlanPreferences(BatchedHeadcountPlanPreferenceStore store, BatchedHeadcountPlanPreferenceQuery query) {
        return query.apply(store.list());
    }
}
