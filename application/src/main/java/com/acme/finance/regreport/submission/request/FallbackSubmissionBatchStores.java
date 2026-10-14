package com.acme.finance.regreport.submission.request;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackSubmissionBatchStores {
    private FallbackSubmissionBatchStores() {}

    public static FallbackSubmissionBatchStore newMemoryFallbackSubmissionBatchStore() {
        return new MemoryFallbackSubmissionBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackSubmissionBatchStore newCachedFallbackSubmissionBatchStore(FallbackSubmissionBatchStore inner, int ttl, Clock clock) {
        return new CachedFallbackSubmissionBatchStore(
                inner,
                Caches.<FallbackSubmissionBatch>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<FallbackSubmissionBatch> findFallbackSubmissionBatches(FallbackSubmissionBatchStore store, FallbackSubmissionBatchQuery query) {
        return query.apply(store.list());
    }
}
