package com.acme.finance.credit.exposure.audit;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyExposureThresholdStores {
    private LegacyExposureThresholdStores() {}

    public static LegacyExposureThresholdStore newMemoryLegacyExposureThresholdStore() {
        return new MemoryLegacyExposureThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyExposureThresholdStore newCachedLegacyExposureThresholdStore(LegacyExposureThresholdStore inner, int ttl, Clock clock) {
        return new CachedLegacyExposureThresholdStore(
                inner,
                Caches.<LegacyExposureThreshold>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<LegacyExposureThreshold> findLegacyExposureThresholds(LegacyExposureThresholdStore store, LegacyExposureThresholdQuery query) {
        return query.apply(store.list());
    }
}
