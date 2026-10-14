package com.acme.finance.credit.creditline.budget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryCreditLineWindowStores {
    private PrimaryCreditLineWindowStores() {}

    public static PrimaryCreditLineWindowStore newMemoryPrimaryCreditLineWindowStore() {
        return new MemoryPrimaryCreditLineWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryCreditLineWindowStore newCachedPrimaryCreditLineWindowStore(PrimaryCreditLineWindowStore inner, int ttl, Clock clock) {
        return new CachedPrimaryCreditLineWindowStore(
                inner,
                Caches.<PrimaryCreditLineWindow>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryCreditLineWindow> findPrimaryCreditLineWindows(PrimaryCreditLineWindowStore store, PrimaryCreditLineWindowQuery query) {
        return query.apply(store.list());
    }
}
