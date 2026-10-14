package com.acme.finance.closeops.periodclose.mapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackPeriodCloseRollupStores {
    private FallbackPeriodCloseRollupStores() {}

    public static FallbackPeriodCloseRollupStore newMemoryFallbackPeriodCloseRollupStore() {
        return new MemoryFallbackPeriodCloseRollupStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackPeriodCloseRollupStore newCachedFallbackPeriodCloseRollupStore(FallbackPeriodCloseRollupStore inner, int ttl, Clock clock) {
        return new CachedFallbackPeriodCloseRollupStore(
                inner,
                Caches.<FallbackPeriodCloseRollup>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<FallbackPeriodCloseRollup> findFallbackPeriodCloseRollups(FallbackPeriodCloseRollupStore store, FallbackPeriodCloseRollupQuery query) {
        return query.apply(store.list());
    }
}
