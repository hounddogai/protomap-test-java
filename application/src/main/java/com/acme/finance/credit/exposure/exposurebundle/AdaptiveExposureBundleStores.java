package com.acme.finance.credit.exposure.exposurebundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveExposureBundleStores {
    private AdaptiveExposureBundleStores() {}

    public static AdaptiveExposureBundleStore newMemoryAdaptiveExposureBundleStore() {
        return new MemoryAdaptiveExposureBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveExposureBundleStore newCachedAdaptiveExposureBundleStore(AdaptiveExposureBundleStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveExposureBundleStore(
                inner,
                Caches.<AdaptiveExposureBundle>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveExposureBundle> findAdaptiveExposureBundles(AdaptiveExposureBundleStore store, AdaptiveExposureBundleQuery query) {
        return query.apply(store.list());
    }
}
