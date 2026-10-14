package com.acme.finance.taxops.nexus.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveNexusBundleStores {
    private AdaptiveNexusBundleStores() {}

    public static AdaptiveNexusBundleStore newMemoryAdaptiveNexusBundleStore() {
        return new MemoryAdaptiveNexusBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveNexusBundleStore newCachedAdaptiveNexusBundleStore(AdaptiveNexusBundleStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveNexusBundleStore(
                inner,
                Caches.<AdaptiveNexusBundle>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveNexusBundle> findAdaptiveNexusBundles(AdaptiveNexusBundleStore store, AdaptiveNexusBundleQuery query) {
        return query.apply(store.list());
    }
}
