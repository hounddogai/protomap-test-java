package com.acme.finance.credit.exposure.threshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ExposureThresholdStores {
    private ExposureThresholdStores() {}

    public static ExposureThresholdStore newMemoryExposureThresholdStore() {
        return new MemoryExposureThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static ExposureThresholdStore newCachedExposureThresholdStore(ExposureThresholdStore inner, int ttl, Clock clock) {
        return new CachedExposureThresholdStore(inner, Caches.<ExposureThreshold>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<ExposureThreshold> findExposureThresholds(ExposureThresholdStore store, ExposureThresholdQuery query) {
        return query.apply(store.list());
    }
}
