package com.acme.finance.revrec.standaloneprice.adjustment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedStandalonePriceClaimStores {
    private BatchedStandalonePriceClaimStores() {}

    public static BatchedStandalonePriceClaimStore newMemoryBatchedStandalonePriceClaimStore() {
        return new MemoryBatchedStandalonePriceClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedStandalonePriceClaimStore newCachedBatchedStandalonePriceClaimStore(BatchedStandalonePriceClaimStore inner, int ttl, Clock clock) {
        return new CachedBatchedStandalonePriceClaimStore(
                inner,
                Caches.<BatchedStandalonePriceClaim>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<BatchedStandalonePriceClaim> findBatchedStandalonePriceClaims(BatchedStandalonePriceClaimStore store, BatchedStandalonePriceClaimQuery query) {
        return query.apply(store.list());
    }
}
