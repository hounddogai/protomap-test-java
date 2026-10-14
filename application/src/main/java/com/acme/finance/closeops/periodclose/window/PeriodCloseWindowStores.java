package com.acme.finance.closeops.periodclose.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PeriodCloseWindowStores {
    private PeriodCloseWindowStores() {}

    public static PeriodCloseWindowStore newMemoryPeriodCloseWindowStore() {
        return new MemoryPeriodCloseWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static PeriodCloseWindowStore newCachedPeriodCloseWindowStore(PeriodCloseWindowStore inner, int ttl, Clock clock) {
        return new CachedPeriodCloseWindowStore(inner, Caches.<PeriodCloseWindow>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<PeriodCloseWindow> findPeriodCloseWindows(PeriodCloseWindowStore store, PeriodCloseWindowQuery query) {
        return query.apply(store.list());
    }
}
