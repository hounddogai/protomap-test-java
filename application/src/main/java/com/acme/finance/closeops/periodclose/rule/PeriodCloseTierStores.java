package com.acme.finance.closeops.periodclose.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PeriodCloseTierStores {
    private PeriodCloseTierStores() {}

    public static PeriodCloseTierStore newMemoryPeriodCloseTierStore() {
        return new MemoryPeriodCloseTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static PeriodCloseTierStore newCachedPeriodCloseTierStore(PeriodCloseTierStore inner, int ttl, Clock clock) {
        return new CachedPeriodCloseTierStore(inner, Caches.<PeriodCloseTier>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<PeriodCloseTier> findPeriodCloseTiers(PeriodCloseTierStore store, PeriodCloseTierQuery query) {
        return query.apply(store.list());
    }
}
