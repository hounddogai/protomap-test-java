package com.acme.finance.credit.exposure.group;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ExposurePolicyStores {
    private ExposurePolicyStores() {}

    public static ExposurePolicyStore newMemoryExposurePolicyStore() {
        return new MemoryExposurePolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static ExposurePolicyStore newCachedExposurePolicyStore(ExposurePolicyStore inner, int ttl, Clock clock) {
        return new CachedExposurePolicyStore(inner, Caches.<ExposurePolicy>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<ExposurePolicy> findExposurePolicies(ExposurePolicyStore store, ExposurePolicyQuery query) {
        return query.apply(store.list());
    }
}
