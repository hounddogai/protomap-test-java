package com.acme.finance.credit.creditline.checkpoint;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedCreditLineRollupStores {
    private BatchedCreditLineRollupStores() {}

    public static BatchedCreditLineRollupStore newMemoryBatchedCreditLineRollupStore() {
        return new MemoryBatchedCreditLineRollupStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedCreditLineRollupStore newCachedBatchedCreditLineRollupStore(BatchedCreditLineRollupStore inner, int ttl, Clock clock) {
        return new CachedBatchedCreditLineRollupStore(
                inner,
                Caches.<BatchedCreditLineRollup>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<BatchedCreditLineRollup> findBatchedCreditLineRollups(BatchedCreditLineRollupStore store, BatchedCreditLineRollupQuery query) {
        return query.apply(store.list());
    }
}
