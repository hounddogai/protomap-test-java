package com.acme.finance.credit.exposure.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ExposureVarianceStores {
    private ExposureVarianceStores() {}

    public static ExposureVarianceStore newMemoryExposureVarianceStore() {
        return new MemoryExposureVarianceStore(new HashMap<>(), new ArrayList<>());
    }

    public static ExposureVarianceStore newCachedExposureVarianceStore(ExposureVarianceStore inner, int ttl, Clock clock) {
        return new CachedExposureVarianceStore(inner, Caches.<ExposureVariance>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<ExposureVariance> findExposureVariances(ExposureVarianceStore store, ExposureVarianceQuery query) {
        return query.apply(store.list());
    }
}
