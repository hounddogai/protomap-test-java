package com.acme.finance.revrec.standaloneprice.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveStandalonePriceBundleStores {
    private AdaptiveStandalonePriceBundleStores() {}

    public static AdaptiveStandalonePriceBundleStore newMemoryAdaptiveStandalonePriceBundleStore() {
        return new MemoryAdaptiveStandalonePriceBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveStandalonePriceBundleStore newCachedAdaptiveStandalonePriceBundleStore(AdaptiveStandalonePriceBundleStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveStandalonePriceBundleStore(
                inner,
                Caches.<AdaptiveStandalonePriceBundle>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveStandalonePriceBundle> findAdaptiveStandalonePriceBundles(AdaptiveStandalonePriceBundleStore store, AdaptiveStandalonePriceBundleQuery query) {
        return query.apply(store.list());
    }
}
