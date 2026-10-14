package com.acme.finance.fpna.variance.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VarianceBundleStores {
    private VarianceBundleStores() {}

    public static VarianceBundleStore newMemoryVarianceBundleStore() {
        return new MemoryVarianceBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static VarianceBundleStore newCachedVarianceBundleStore(VarianceBundleStore inner, int ttl, Clock clock) {
        return new CachedVarianceBundleStore(inner, Caches.<VarianceBundle>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<VarianceBundle> findVarianceBundles(VarianceBundleStore store, VarianceBundleQuery query) {
        return query.apply(store.list());
    }
}
