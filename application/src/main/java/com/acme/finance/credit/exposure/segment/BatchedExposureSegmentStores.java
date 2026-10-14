package com.acme.finance.credit.exposure.segment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedExposureSegmentStores {
    private BatchedExposureSegmentStores() {}

    public static BatchedExposureSegmentStore newMemoryBatchedExposureSegmentStore() {
        return new MemoryBatchedExposureSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedExposureSegmentStore newCachedBatchedExposureSegmentStore(BatchedExposureSegmentStore inner, int ttl, Clock clock) {
        return new CachedBatchedExposureSegmentStore(
                inner,
                Caches.<BatchedExposureSegment>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<BatchedExposureSegment> findBatchedExposureSegments(BatchedExposureSegmentStore store, BatchedExposureSegmentQuery query) {
        return query.apply(store.list());
    }
}
