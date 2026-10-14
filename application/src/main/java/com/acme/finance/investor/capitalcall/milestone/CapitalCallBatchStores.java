package com.acme.finance.investor.capitalcall.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CapitalCallBatchStores {
    private CapitalCallBatchStores() {}

    public static CapitalCallBatchStore newMemoryCapitalCallBatchStore() {
        return new MemoryCapitalCallBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static CapitalCallBatchStore newCachedCapitalCallBatchStore(CapitalCallBatchStore inner, int ttl, Clock clock) {
        return new CachedCapitalCallBatchStore(inner, Caches.<CapitalCallBatch>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<CapitalCallBatch> findCapitalCallBatches(CapitalCallBatchStore store, CapitalCallBatchQuery query) {
        return query.apply(store.list());
    }
}
