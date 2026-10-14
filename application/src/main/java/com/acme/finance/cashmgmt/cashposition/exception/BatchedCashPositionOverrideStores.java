package com.acme.finance.cashmgmt.cashposition.exception;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedCashPositionOverrideStores {
    private BatchedCashPositionOverrideStores() {}

    public static BatchedCashPositionOverrideStore newMemoryBatchedCashPositionOverrideStore() {
        return new MemoryBatchedCashPositionOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedCashPositionOverrideStore newCachedBatchedCashPositionOverrideStore(BatchedCashPositionOverrideStore inner, int ttl, Clock clock) {
        return new CachedBatchedCashPositionOverrideStore(
                inner,
                Caches.<BatchedCashPositionOverride>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<BatchedCashPositionOverride> findBatchedCashPositionOverrides(BatchedCashPositionOverrideStore store, BatchedCashPositionOverrideQuery query) {
        return query.apply(store.list());
    }
}
