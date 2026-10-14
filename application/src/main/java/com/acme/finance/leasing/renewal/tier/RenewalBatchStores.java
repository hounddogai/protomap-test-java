package com.acme.finance.leasing.renewal.tier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RenewalBatchStores {
    private RenewalBatchStores() {}

    public static RenewalBatchStore newMemoryRenewalBatchStore() {
        return new MemoryRenewalBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static RenewalBatchStore newCachedRenewalBatchStore(RenewalBatchStore inner, int ttl, Clock clock) {
        return new CachedRenewalBatchStore(inner, Caches.<RenewalBatch>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<RenewalBatch> findRenewalBatches(RenewalBatchStore store, RenewalBatchQuery query) {
        return query.apply(store.list());
    }
}
