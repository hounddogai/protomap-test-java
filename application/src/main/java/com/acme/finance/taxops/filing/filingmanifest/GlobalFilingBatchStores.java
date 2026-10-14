package com.acme.finance.taxops.filing.filingmanifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalFilingBatchStores {
    private GlobalFilingBatchStores() {}

    public static GlobalFilingBatchStore newMemoryGlobalFilingBatchStore() {
        return new MemoryGlobalFilingBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalFilingBatchStore newCachedGlobalFilingBatchStore(GlobalFilingBatchStore inner, int ttl, Clock clock) {
        return new CachedGlobalFilingBatchStore(inner, Caches.<GlobalFilingBatch>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<GlobalFilingBatch> findGlobalFilingBatches(GlobalFilingBatchStore store, GlobalFilingBatchQuery query) {
        return query.apply(store.list());
    }
}
