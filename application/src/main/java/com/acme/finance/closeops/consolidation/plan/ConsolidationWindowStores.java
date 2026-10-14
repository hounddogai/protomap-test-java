package com.acme.finance.closeops.consolidation.plan;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ConsolidationWindowStores {
    private ConsolidationWindowStores() {}

    public static ConsolidationWindowStore newMemoryConsolidationWindowStore() {
        return new MemoryConsolidationWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static ConsolidationWindowStore newCachedConsolidationWindowStore(ConsolidationWindowStore inner, int ttl, Clock clock) {
        return new CachedConsolidationWindowStore(
                inner,
                Caches.<ConsolidationWindow>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<ConsolidationWindow> findConsolidationWindows(ConsolidationWindowStore store, ConsolidationWindowQuery query) {
        return query.apply(store.list());
    }
}
