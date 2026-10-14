package com.acme.finance.credit.exposure.segment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedExposureBundleStores {
    private BatchedExposureBundleStores() {}

    public static BatchedExposureBundleStore newMemoryBatchedExposureBundleStore() {
        return new MemoryBatchedExposureBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedExposureBundleStore newCachedBatchedExposureBundleStore(BatchedExposureBundleStore inner, int ttl, Clock clock) {
        return new CachedBatchedExposureBundleStore(
                inner,
                Caches.<BatchedExposureBundle>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<BatchedExposureBundle> findBatchedExposureBundles(BatchedExposureBundleStore store, BatchedExposureBundleQuery query) {
        return query.apply(store.list());
    }
}
