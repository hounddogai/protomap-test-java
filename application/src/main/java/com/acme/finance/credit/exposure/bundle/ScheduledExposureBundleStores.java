package com.acme.finance.credit.exposure.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledExposureBundleStores {
    private ScheduledExposureBundleStores() {}

    public static ScheduledExposureBundleStore newMemoryScheduledExposureBundleStore() {
        return new MemoryScheduledExposureBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledExposureBundleStore newCachedScheduledExposureBundleStore(ScheduledExposureBundleStore inner, int ttl, Clock clock) {
        return new CachedScheduledExposureBundleStore(
                inner,
                Caches.<ScheduledExposureBundle>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledExposureBundle> findScheduledExposureBundles(ScheduledExposureBundleStore store, ScheduledExposureBundleQuery query) {
        return query.apply(store.list());
    }
}
