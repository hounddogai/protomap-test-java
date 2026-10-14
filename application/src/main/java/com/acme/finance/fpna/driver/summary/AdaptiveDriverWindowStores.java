package com.acme.finance.fpna.driver.summary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveDriverWindowStores {
    private AdaptiveDriverWindowStores() {}

    public static AdaptiveDriverWindowStore newMemoryAdaptiveDriverWindowStore() {
        return new MemoryAdaptiveDriverWindowStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveDriverWindowStore newCachedAdaptiveDriverWindowStore(AdaptiveDriverWindowStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveDriverWindowStore(
                inner,
                Caches.<AdaptiveDriverWindow>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveDriverWindow> findAdaptiveDriverWindows(AdaptiveDriverWindowStore store, AdaptiveDriverWindowQuery query) {
        return query.apply(store.list());
    }
}
