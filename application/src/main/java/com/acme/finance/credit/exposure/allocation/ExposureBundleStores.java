package com.acme.finance.credit.exposure.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ExposureBundleStores {
    private ExposureBundleStores() {}

    public static ExposureBundleStore newMemoryExposureBundleStore() {
        return new MemoryExposureBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static ExposureBundleStore newCachedExposureBundleStore(ExposureBundleStore inner, int ttl, Clock clock) {
        return new CachedExposureBundleStore(inner, Caches.<ExposureBundle>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<ExposureBundle> findExposureBundles(ExposureBundleStore store, ExposureBundleQuery query) {
        return query.apply(store.list());
    }
}
