package com.acme.finance.taxops.taxreturn.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedTaxReturnGroupStores {
    private BatchedTaxReturnGroupStores() {}

    public static BatchedTaxReturnGroupStore newMemoryBatchedTaxReturnGroupStore() {
        return new MemoryBatchedTaxReturnGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedTaxReturnGroupStore newCachedBatchedTaxReturnGroupStore(BatchedTaxReturnGroupStore inner, int ttl, Clock clock) {
        return new CachedBatchedTaxReturnGroupStore(
                inner,
                Caches.<BatchedTaxReturnGroup>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<BatchedTaxReturnGroup> findBatchedTaxReturnGroups(BatchedTaxReturnGroupStore store, BatchedTaxReturnGroupQuery query) {
        return query.apply(store.list());
    }
}
