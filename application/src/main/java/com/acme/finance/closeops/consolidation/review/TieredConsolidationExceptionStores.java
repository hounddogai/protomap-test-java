package com.acme.finance.closeops.consolidation.review;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredConsolidationExceptionStores {
    private TieredConsolidationExceptionStores() {}

    public static TieredConsolidationExceptionStore newMemoryTieredConsolidationExceptionStore() {
        return new MemoryTieredConsolidationExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredConsolidationExceptionStore newCachedTieredConsolidationExceptionStore(TieredConsolidationExceptionStore inner, int ttl, Clock clock) {
        return new CachedTieredConsolidationExceptionStore(
                inner,
                Caches.<TieredConsolidationException>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<TieredConsolidationException> findTieredConsolidationExceptions(TieredConsolidationExceptionStore store, TieredConsolidationExceptionQuery query) {
        return query.apply(store.list());
    }
}
