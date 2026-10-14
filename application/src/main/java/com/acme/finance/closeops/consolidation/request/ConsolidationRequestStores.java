package com.acme.finance.closeops.consolidation.request;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ConsolidationRequestStores {
    private ConsolidationRequestStores() {}

    public static ConsolidationRequestStore newMemoryConsolidationRequestStore() {
        return new MemoryConsolidationRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static ConsolidationRequestStore newCachedConsolidationRequestStore(ConsolidationRequestStore inner, int ttl, Clock clock) {
        return new CachedConsolidationRequestStore(
                inner,
                Caches.<ConsolidationRequest>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<ConsolidationRequest> findConsolidationRequests(ConsolidationRequestStore store, ConsolidationRequestQuery query) {
        return query.apply(store.list());
    }
}
