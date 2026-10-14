package com.acme.finance.closeops.consolidation.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ConsolidationCycleStores {
    private ConsolidationCycleStores() {}

    public static ConsolidationCycleStore newMemoryConsolidationCycleStore() {
        return new MemoryConsolidationCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static ConsolidationCycleStore newCachedConsolidationCycleStore(ConsolidationCycleStore inner, int ttl, Clock clock) {
        return new CachedConsolidationCycleStore(inner, Caches.<ConsolidationCycle>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ConsolidationCycle> findConsolidationCycles(ConsolidationCycleStore store, ConsolidationCycleQuery query) {
        return query.apply(store.list());
    }
}
