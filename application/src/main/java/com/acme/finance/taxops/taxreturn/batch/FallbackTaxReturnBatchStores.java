package com.acme.finance.taxops.taxreturn.batch;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackTaxReturnBatchStores {
    private FallbackTaxReturnBatchStores() {}

    public static FallbackTaxReturnBatchStore newMemoryFallbackTaxReturnBatchStore() {
        return new MemoryFallbackTaxReturnBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackTaxReturnBatchStore newCachedFallbackTaxReturnBatchStore(FallbackTaxReturnBatchStore inner, int ttl, Clock clock) {
        return new CachedFallbackTaxReturnBatchStore(
                inner,
                Caches.<FallbackTaxReturnBatch>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<FallbackTaxReturnBatch> findFallbackTaxReturnBatches(FallbackTaxReturnBatchStore store, FallbackTaxReturnBatchQuery query) {
        return query.apply(store.list());
    }
}
