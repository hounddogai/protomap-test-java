package com.acme.finance.spendctl.spendlimit.limitrule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedSpendLimitSlotStores {
    private BatchedSpendLimitSlotStores() {}

    public static BatchedSpendLimitSlotStore newMemoryBatchedSpendLimitSlotStore() {
        return new MemoryBatchedSpendLimitSlotStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedSpendLimitSlotStore newCachedBatchedSpendLimitSlotStore(BatchedSpendLimitSlotStore inner, int ttl, Clock clock) {
        return new CachedBatchedSpendLimitSlotStore(
                inner,
                Caches.<BatchedSpendLimitSlot>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<BatchedSpendLimitSlot> findBatchedSpendLimitSlots(BatchedSpendLimitSlotStore store, BatchedSpendLimitSlotQuery query) {
        return query.apply(store.list());
    }
}
