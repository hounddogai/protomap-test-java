package com.acme.finance.fpna.variance.profile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingVariancePolicyStores {
    private PendingVariancePolicyStores() {}

    public static PendingVariancePolicyStore newMemoryPendingVariancePolicyStore() {
        return new MemoryPendingVariancePolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingVariancePolicyStore newCachedPendingVariancePolicyStore(PendingVariancePolicyStore inner, int ttl, Clock clock) {
        return new CachedPendingVariancePolicyStore(
                inner,
                Caches.<PendingVariancePolicy>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<PendingVariancePolicy> findPendingVariancePolicies(PendingVariancePolicyStore store, PendingVariancePolicyQuery query) {
        return query.apply(store.list());
    }
}
