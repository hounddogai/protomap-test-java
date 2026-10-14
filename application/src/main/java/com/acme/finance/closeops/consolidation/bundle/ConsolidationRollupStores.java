package com.acme.finance.closeops.consolidation.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ConsolidationRollupStores {
    private ConsolidationRollupStores() {}

    public static ConsolidationRollupStore newMemoryConsolidationRollupStore() {
        return new MemoryConsolidationRollupStore(new HashMap<>(), new ArrayList<>());
    }

    public static ConsolidationRollupStore newCachedConsolidationRollupStore(ConsolidationRollupStore inner, int ttl, Clock clock) {
        return new CachedConsolidationRollupStore(
                inner,
                Caches.<ConsolidationRollup>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<ConsolidationRollup> findConsolidationRollups(ConsolidationRollupStore store, ConsolidationRollupQuery query) {
        return query.apply(store.list());
    }
}
