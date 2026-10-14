package com.acme.finance.fpna.driver.window;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictDriverWindowStores {
    private StrictDriverWindowStores() {}

    public static StrictDriverWindowStore newMemoryStrictDriverWindowStore() {
        return new MemoryStrictDriverWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictDriverWindowStore newCachedStrictDriverWindowStore(StrictDriverWindowStore inner, int ttl, Clock clock) {
        return new CachedStrictDriverWindowStore(inner, Caches.<StrictDriverWindow>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<StrictDriverWindow> findStrictDriverWindows(StrictDriverWindowStore store, StrictDriverWindowQuery query) {
        return query.apply(store.list());
    }
}
