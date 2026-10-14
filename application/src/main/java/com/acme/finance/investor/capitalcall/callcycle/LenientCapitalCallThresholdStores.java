package com.acme.finance.investor.capitalcall.callcycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientCapitalCallThresholdStores {
    private LenientCapitalCallThresholdStores() {}

    public static LenientCapitalCallThresholdStore newMemoryLenientCapitalCallThresholdStore() {
        return new MemoryLenientCapitalCallThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientCapitalCallThresholdStore newCachedLenientCapitalCallThresholdStore(LenientCapitalCallThresholdStore inner, int ttl, Clock clock) {
        return new CachedLenientCapitalCallThresholdStore(
                inner,
                Caches.<LenientCapitalCallThreshold>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<LenientCapitalCallThreshold> findLenientCapitalCallThresholds(LenientCapitalCallThresholdStore store, LenientCapitalCallThresholdQuery query) {
        return query.apply(store.list());
    }
}
