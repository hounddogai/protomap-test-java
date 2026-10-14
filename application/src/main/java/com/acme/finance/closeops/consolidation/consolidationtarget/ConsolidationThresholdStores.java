package com.acme.finance.closeops.consolidation.consolidationtarget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ConsolidationThresholdStores {
    private ConsolidationThresholdStores() {}

    public static ConsolidationThresholdStore newMemoryConsolidationThresholdStore() {
        return new MemoryConsolidationThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static ConsolidationThresholdStore newCachedConsolidationThresholdStore(ConsolidationThresholdStore inner, int ttl, Clock clock) {
        return new CachedConsolidationThresholdStore(
                inner,
                Caches.<ConsolidationThreshold>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<ConsolidationThreshold> findConsolidationThresholds(ConsolidationThresholdStore store, ConsolidationThresholdQuery query) {
        return query.apply(store.list());
    }
}
