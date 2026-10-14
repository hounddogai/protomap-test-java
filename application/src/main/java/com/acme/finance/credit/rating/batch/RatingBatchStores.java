package com.acme.finance.credit.rating.batch;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RatingBatchStores {
    private RatingBatchStores() {}

    public static RatingBatchStore newMemoryRatingBatchStore() {
        return new MemoryRatingBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static RatingBatchStore newCachedRatingBatchStore(RatingBatchStore inner, int ttl, Clock clock) {
        return new CachedRatingBatchStore(inner, Caches.<RatingBatch>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<RatingBatch> findRatingBatches(RatingBatchStore store, RatingBatchQuery query) {
        return query.apply(store.list());
    }
}
