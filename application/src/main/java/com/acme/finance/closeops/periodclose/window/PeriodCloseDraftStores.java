package com.acme.finance.closeops.periodclose.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PeriodCloseDraftStores {
    private PeriodCloseDraftStores() {}

    public static PeriodCloseDraftStore newMemoryPeriodCloseDraftStore() {
        return new MemoryPeriodCloseDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static PeriodCloseDraftStore newCachedPeriodCloseDraftStore(PeriodCloseDraftStore inner, int ttl, Clock clock) {
        return new CachedPeriodCloseDraftStore(inner, Caches.<PeriodCloseDraft>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<PeriodCloseDraft> findPeriodCloseDrafts(PeriodCloseDraftStore store, PeriodCloseDraftQuery query) {
        return query.apply(store.list());
    }
}
