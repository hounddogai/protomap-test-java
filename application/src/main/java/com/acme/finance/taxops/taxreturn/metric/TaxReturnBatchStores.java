package com.acme.finance.taxops.taxreturn.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxReturnBatchStores {
    private TaxReturnBatchStores() {}

    public static TaxReturnBatchStore newMemoryTaxReturnBatchStore() {
        return new MemoryTaxReturnBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxReturnBatchStore newCachedTaxReturnBatchStore(TaxReturnBatchStore inner, int ttl, Clock clock) {
        return new CachedTaxReturnBatchStore(inner, Caches.<TaxReturnBatch>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<TaxReturnBatch> findTaxReturnBatches(TaxReturnBatchStore store, TaxReturnBatchQuery query) {
        return query.apply(store.list());
    }
}
