package com.acme.finance.closeops.consolidation.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ConsolidationTargetStores {
    private ConsolidationTargetStores() {}

    public static ConsolidationTargetStore newMemoryConsolidationTargetStore() {
        return new MemoryConsolidationTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static ConsolidationTargetStore newCachedConsolidationTargetStore(ConsolidationTargetStore inner, int ttl, Clock clock) {
        return new CachedConsolidationTargetStore(inner, Caches.<ConsolidationTarget>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<ConsolidationTarget> findConsolidationTargets(ConsolidationTargetStore store, ConsolidationTargetQuery query) {
        return query.apply(store.list());
    }
}
