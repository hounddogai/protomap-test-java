package com.acme.finance.closeops.consolidation.review;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackConsolidationRollupStores {
    private FallbackConsolidationRollupStores() {}

    public static FallbackConsolidationRollupStore newMemoryFallbackConsolidationRollupStore() {
        return new MemoryFallbackConsolidationRollupStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackConsolidationRollupStore newCachedFallbackConsolidationRollupStore(FallbackConsolidationRollupStore inner, int ttl, Clock clock) {
        return new CachedFallbackConsolidationRollupStore(
                inner,
                Caches.<FallbackConsolidationRollup>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<FallbackConsolidationRollup> findFallbackConsolidationRollups(FallbackConsolidationRollupStore store, FallbackConsolidationRollupQuery query) {
        return query.apply(store.list());
    }
}
