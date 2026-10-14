package com.acme.finance.taxops.taxreturn.assignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedTaxReturnBatchStores {
    private CappedTaxReturnBatchStores() {}

    public static CappedTaxReturnBatchStore newMemoryCappedTaxReturnBatchStore() {
        return new MemoryCappedTaxReturnBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedTaxReturnBatchStore newCachedCappedTaxReturnBatchStore(CappedTaxReturnBatchStore inner, int ttl, Clock clock) {
        return new CachedCappedTaxReturnBatchStore(
                inner,
                Caches.<CappedTaxReturnBatch>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<CappedTaxReturnBatch> findCappedTaxReturnBatches(CappedTaxReturnBatchStore store, CappedTaxReturnBatchQuery query) {
        return query.apply(store.list());
    }
}
