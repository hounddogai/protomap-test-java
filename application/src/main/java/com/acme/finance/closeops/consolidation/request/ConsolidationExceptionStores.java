package com.acme.finance.closeops.consolidation.request;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ConsolidationExceptionStores {
    private ConsolidationExceptionStores() {}

    public static ConsolidationExceptionStore newMemoryConsolidationExceptionStore() {
        return new MemoryConsolidationExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static ConsolidationExceptionStore newCachedConsolidationExceptionStore(ConsolidationExceptionStore inner, int ttl, Clock clock) {
        return new CachedConsolidationExceptionStore(
                inner,
                Caches.<ConsolidationException>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<ConsolidationException> findConsolidationExceptions(ConsolidationExceptionStore store, ConsolidationExceptionQuery query) {
        return query.apply(store.list());
    }
}
