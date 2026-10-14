package com.acme.finance.leasing.rightofuse.useplan;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedRightOfUseTierStores {
    private BatchedRightOfUseTierStores() {}

    public static BatchedRightOfUseTierStore newMemoryBatchedRightOfUseTierStore() {
        return new MemoryBatchedRightOfUseTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedRightOfUseTierStore newCachedBatchedRightOfUseTierStore(BatchedRightOfUseTierStore inner, int ttl, Clock clock) {
        return new CachedBatchedRightOfUseTierStore(
                inner,
                Caches.<BatchedRightOfUseTier>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<BatchedRightOfUseTier> findBatchedRightOfUseTiers(BatchedRightOfUseTierStore store, BatchedRightOfUseTierQuery query) {
        return query.apply(store.list());
    }
}
