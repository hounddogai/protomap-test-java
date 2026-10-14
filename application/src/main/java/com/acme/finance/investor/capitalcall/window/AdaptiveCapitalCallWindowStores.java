package com.acme.finance.investor.capitalcall.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveCapitalCallWindowStores {
    private AdaptiveCapitalCallWindowStores() {}

    public static AdaptiveCapitalCallWindowStore newMemoryAdaptiveCapitalCallWindowStore() {
        return new MemoryAdaptiveCapitalCallWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveCapitalCallWindowStore newCachedAdaptiveCapitalCallWindowStore(AdaptiveCapitalCallWindowStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveCapitalCallWindowStore(
                inner,
                Caches.<AdaptiveCapitalCallWindow>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveCapitalCallWindow> findAdaptiveCapitalCallWindows(AdaptiveCapitalCallWindowStore store, AdaptiveCapitalCallWindowQuery query) {
        return query.apply(store.list());
    }
}
