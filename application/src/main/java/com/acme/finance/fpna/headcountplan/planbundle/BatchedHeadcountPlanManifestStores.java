package com.acme.finance.fpna.headcountplan.planbundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedHeadcountPlanManifestStores {
    private BatchedHeadcountPlanManifestStores() {}

    public static BatchedHeadcountPlanManifestStore newMemoryBatchedHeadcountPlanManifestStore() {
        return new MemoryBatchedHeadcountPlanManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedHeadcountPlanManifestStore newCachedBatchedHeadcountPlanManifestStore(BatchedHeadcountPlanManifestStore inner, int ttl, Clock clock) {
        return new CachedBatchedHeadcountPlanManifestStore(
                inner,
                Caches.<BatchedHeadcountPlanManifest>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<BatchedHeadcountPlanManifest> findBatchedHeadcountPlanManifests(BatchedHeadcountPlanManifestStore store, BatchedHeadcountPlanManifestQuery query) {
        return query.apply(store.list());
    }
}
