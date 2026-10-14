package com.acme.finance.regreport.filing.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FilingBatchStores {
    private FilingBatchStores() {}

    public static FilingBatchStore newMemoryFilingBatchStore() {
        return new MemoryFilingBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static FilingBatchStore newCachedFilingBatchStore(FilingBatchStore inner, int ttl, Clock clock) {
        return new CachedFilingBatchStore(inner, Caches.<FilingBatch>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<FilingBatch> findFilingBatches(FilingBatchStore store, FilingBatchQuery query) {
        return query.apply(store.list());
    }
}
