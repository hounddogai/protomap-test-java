package com.acme.finance.leasing.rightofuse.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedRightOfUseDraftStores {
    private BatchedRightOfUseDraftStores() {}

    public static BatchedRightOfUseDraftStore newMemoryBatchedRightOfUseDraftStore() {
        return new MemoryBatchedRightOfUseDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedRightOfUseDraftStore newCachedBatchedRightOfUseDraftStore(BatchedRightOfUseDraftStore inner, int ttl, Clock clock) {
        return new CachedBatchedRightOfUseDraftStore(
                inner,
                Caches.<BatchedRightOfUseDraft>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<BatchedRightOfUseDraft> findBatchedRightOfUseDrafts(BatchedRightOfUseDraftStore store, BatchedRightOfUseDraftQuery query) {
        return query.apply(store.list());
    }
}
