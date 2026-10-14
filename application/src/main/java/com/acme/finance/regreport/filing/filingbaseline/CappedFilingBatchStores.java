package com.acme.finance.regreport.filing.filingbaseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedFilingBatchStores {
    private CappedFilingBatchStores() {}

    public static CappedFilingBatchStore newMemoryCappedFilingBatchStore() {
        return new MemoryCappedFilingBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedFilingBatchStore newCachedCappedFilingBatchStore(CappedFilingBatchStore inner, int ttl, Clock clock) {
        return new CachedCappedFilingBatchStore(inner, Caches.<CappedFilingBatch>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<CappedFilingBatch> findCappedFilingBatches(CappedFilingBatchStore store, CappedFilingBatchQuery query) {
        return query.apply(store.list());
    }
}
