package com.acme.finance.credit.exposure.exposurebundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ExposureProfileStores {
    private ExposureProfileStores() {}

    public static ExposureProfileStore newMemoryExposureProfileStore() {
        return new MemoryExposureProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static ExposureProfileStore newCachedExposureProfileStore(ExposureProfileStore inner, int ttl, Clock clock) {
        return new CachedExposureProfileStore(inner, Caches.<ExposureProfile>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<ExposureProfile> findExposureProfiles(ExposureProfileStore store, ExposureProfileQuery query) {
        return query.apply(store.list());
    }
}
