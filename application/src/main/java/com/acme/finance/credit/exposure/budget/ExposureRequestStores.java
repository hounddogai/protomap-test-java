package com.acme.finance.credit.exposure.budget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ExposureRequestStores {
    private ExposureRequestStores() {}

    public static ExposureRequestStore newMemoryExposureRequestStore() {
        return new MemoryExposureRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static ExposureRequestStore newCachedExposureRequestStore(ExposureRequestStore inner, int ttl, Clock clock) {
        return new CachedExposureRequestStore(inner, Caches.<ExposureRequest>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<ExposureRequest> findExposureRequests(ExposureRequestStore store, ExposureRequestQuery query) {
        return query.apply(store.list());
    }
}
