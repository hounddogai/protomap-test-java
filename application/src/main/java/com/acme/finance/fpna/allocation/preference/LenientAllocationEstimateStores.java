package com.acme.finance.fpna.allocation.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientAllocationEstimateStores {
    private LenientAllocationEstimateStores() {}

    public static LenientAllocationEstimateStore newMemoryLenientAllocationEstimateStore() {
        return new MemoryLenientAllocationEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientAllocationEstimateStore newCachedLenientAllocationEstimateStore(LenientAllocationEstimateStore inner, int ttl, Clock clock) {
        return new CachedLenientAllocationEstimateStore(
                inner,
                Caches.<LenientAllocationEstimate>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<LenientAllocationEstimate> findLenientAllocationEstimates(LenientAllocationEstimateStore store, LenientAllocationEstimateQuery query) {
        return query.apply(store.list());
    }
}
