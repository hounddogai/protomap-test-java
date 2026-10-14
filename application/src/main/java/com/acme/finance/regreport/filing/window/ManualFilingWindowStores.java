package com.acme.finance.regreport.filing.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualFilingWindowStores {
    private ManualFilingWindowStores() {}

    public static ManualFilingWindowStore newMemoryManualFilingWindowStore() {
        return new MemoryManualFilingWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualFilingWindowStore newCachedManualFilingWindowStore(ManualFilingWindowStore inner, int ttl, Clock clock) {
        return new CachedManualFilingWindowStore(inner, Caches.<ManualFilingWindow>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ManualFilingWindow> findManualFilingWindows(ManualFilingWindowStore store, ManualFilingWindowQuery query) {
        return query.apply(store.list());
    }
}
