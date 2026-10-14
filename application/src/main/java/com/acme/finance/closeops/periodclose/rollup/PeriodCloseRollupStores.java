package com.acme.finance.closeops.periodclose.rollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PeriodCloseRollupStores {
    private PeriodCloseRollupStores() {}

    public static PeriodCloseRollupStore newMemoryPeriodCloseRollupStore() {
        return new MemoryPeriodCloseRollupStore(new HashMap<>(), new ArrayList<>());
    }

    public static PeriodCloseRollupStore newCachedPeriodCloseRollupStore(PeriodCloseRollupStore inner, int ttl, Clock clock) {
        return new CachedPeriodCloseRollupStore(inner, Caches.<PeriodCloseRollup>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<PeriodCloseRollup> findPeriodCloseRollups(PeriodCloseRollupStore store, PeriodCloseRollupQuery query) {
        return query.apply(store.list());
    }
}
