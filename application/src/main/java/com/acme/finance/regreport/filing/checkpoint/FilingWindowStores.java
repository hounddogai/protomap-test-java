package com.acme.finance.regreport.filing.checkpoint;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FilingWindowStores {
    private FilingWindowStores() {}

    public static FilingWindowStore newMemoryFilingWindowStore() {
        return new MemoryFilingWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static FilingWindowStore newCachedFilingWindowStore(FilingWindowStore inner, int ttl, Clock clock) {
        return new CachedFilingWindowStore(inner, Caches.<FilingWindow>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<FilingWindow> findFilingWindows(FilingWindowStore store, FilingWindowQuery query) {
        return query.apply(store.list());
    }
}
