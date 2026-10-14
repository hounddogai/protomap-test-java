package com.acme.finance.credit.exposure.budget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredExposureBundleStores {
    private TieredExposureBundleStores() {}

    public static TieredExposureBundleStore newMemoryTieredExposureBundleStore() {
        return new MemoryTieredExposureBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredExposureBundleStore newCachedTieredExposureBundleStore(TieredExposureBundleStore inner, int ttl, Clock clock) {
        return new CachedTieredExposureBundleStore(
                inner,
                Caches.<TieredExposureBundle>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<TieredExposureBundle> findTieredExposureBundles(TieredExposureBundleStore store, TieredExposureBundleQuery query) {
        return query.apply(store.list());
    }
}
