package com.acme.finance.credit.exposure.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ExposureExceptionStores {
    private ExposureExceptionStores() {}

    public static ExposureExceptionStore newMemoryExposureExceptionStore() {
        return new MemoryExposureExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static ExposureExceptionStore newCachedExposureExceptionStore(ExposureExceptionStore inner, int ttl, Clock clock) {
        return new CachedExposureExceptionStore(inner, Caches.<ExposureException>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<ExposureException> findExposureExceptions(ExposureExceptionStore store, ExposureExceptionQuery query) {
        return query.apply(store.list());
    }
}
