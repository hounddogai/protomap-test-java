package com.acme.finance.credit.exposure.threshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ExposureRollupStores {
    private ExposureRollupStores() {}

    public static ExposureRollupStore newMemoryExposureRollupStore() {
        return new MemoryExposureRollupStore(new HashMap<>(), new ArrayList<>());
    }

    public static ExposureRollupStore newCachedExposureRollupStore(ExposureRollupStore inner, int ttl, Clock clock) {
        return new CachedExposureRollupStore(inner, Caches.<ExposureRollup>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<ExposureRollup> findExposureRollups(ExposureRollupStore store, ExposureRollupQuery query) {
        return query.apply(store.list());
    }
}
