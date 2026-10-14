package com.acme.finance.fpna.headcountplan.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class HeadcountPlanBatchStores {
    private HeadcountPlanBatchStores() {}

    public static HeadcountPlanBatchStore newMemoryHeadcountPlanBatchStore() {
        return new MemoryHeadcountPlanBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static HeadcountPlanBatchStore newCachedHeadcountPlanBatchStore(HeadcountPlanBatchStore inner, int ttl, Clock clock) {
        return new CachedHeadcountPlanBatchStore(inner, Caches.<HeadcountPlanBatch>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<HeadcountPlanBatch> findHeadcountPlanBatches(HeadcountPlanBatchStore store, HeadcountPlanBatchQuery query) {
        return query.apply(store.list());
    }
}
