package com.acme.finance.credit.rating.exception;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedRatingBatchStores {
    private BatchedRatingBatchStores() {}

    public static BatchedRatingBatchStore newMemoryBatchedRatingBatchStore() {
        return new MemoryBatchedRatingBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedRatingBatchStore newCachedBatchedRatingBatchStore(BatchedRatingBatchStore inner, int ttl, Clock clock) {
        return new CachedBatchedRatingBatchStore(inner, Caches.<BatchedRatingBatch>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<BatchedRatingBatch> findBatchedRatingBatches(BatchedRatingBatchStore store, BatchedRatingBatchQuery query) {
        return query.apply(store.list());
    }
}
