package com.acme.finance.credit.exposure.exposuresegment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ExposureTargetStores {
    private ExposureTargetStores() {}

    public static ExposureTargetStore newMemoryExposureTargetStore() {
        return new MemoryExposureTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static ExposureTargetStore newCachedExposureTargetStore(ExposureTargetStore inner, int ttl, Clock clock) {
        return new CachedExposureTargetStore(inner, Caches.<ExposureTarget>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ExposureTarget> findExposureTargets(ExposureTargetStore store, ExposureTargetQuery query) {
        return query.apply(store.list());
    }
}
