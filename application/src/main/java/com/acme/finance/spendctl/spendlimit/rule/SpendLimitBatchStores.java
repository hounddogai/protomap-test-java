package com.acme.finance.spendctl.spendlimit.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SpendLimitBatchStores {
    private SpendLimitBatchStores() {}

    public static SpendLimitBatchStore newMemorySpendLimitBatchStore() {
        return new MemorySpendLimitBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static SpendLimitBatchStore newCachedSpendLimitBatchStore(SpendLimitBatchStore inner, int ttl, Clock clock) {
        return new CachedSpendLimitBatchStore(inner, Caches.<SpendLimitBatch>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<SpendLimitBatch> findSpendLimitBatches(SpendLimitBatchStore store, SpendLimitBatchQuery query) {
        return query.apply(store.list());
    }
}
