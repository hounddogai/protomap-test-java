package com.acme.finance.investor.distribution.review;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingDistributionOverrideStores {
    private PendingDistributionOverrideStores() {}

    public static PendingDistributionOverrideStore newMemoryPendingDistributionOverrideStore() {
        return new MemoryPendingDistributionOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingDistributionOverrideStore newCachedPendingDistributionOverrideStore(PendingDistributionOverrideStore inner, int ttl, Clock clock) {
        return new CachedPendingDistributionOverrideStore(
                inner,
                Caches.<PendingDistributionOverride>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<PendingDistributionOverride> findPendingDistributionOverrides(PendingDistributionOverrideStore store, PendingDistributionOverrideQuery query) {
        return query.apply(store.list());
    }
}
