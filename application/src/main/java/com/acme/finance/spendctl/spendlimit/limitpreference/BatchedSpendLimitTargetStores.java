package com.acme.finance.spendctl.spendlimit.limitpreference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedSpendLimitTargetStores {
    private BatchedSpendLimitTargetStores() {}

    public static BatchedSpendLimitTargetStore newMemoryBatchedSpendLimitTargetStore() {
        return new MemoryBatchedSpendLimitTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedSpendLimitTargetStore newCachedBatchedSpendLimitTargetStore(BatchedSpendLimitTargetStore inner, int ttl, Clock clock) {
        return new CachedBatchedSpendLimitTargetStore(
                inner,
                Caches.<BatchedSpendLimitTarget>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<BatchedSpendLimitTarget> findBatchedSpendLimitTargets(BatchedSpendLimitTargetStore store, BatchedSpendLimitTargetQuery query) {
        return query.apply(store.list());
    }
}
