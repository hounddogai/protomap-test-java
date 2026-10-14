package com.acme.finance.credit.exposure.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ExposureClaimStores {
    private ExposureClaimStores() {}

    public static ExposureClaimStore newMemoryExposureClaimStore() {
        return new MemoryExposureClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static ExposureClaimStore newCachedExposureClaimStore(ExposureClaimStore inner, int ttl, Clock clock) {
        return new CachedExposureClaimStore(inner, Caches.<ExposureClaim>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<ExposureClaim> findExposureClaims(ExposureClaimStore store, ExposureClaimQuery query) {
        return query.apply(store.list());
    }
}
