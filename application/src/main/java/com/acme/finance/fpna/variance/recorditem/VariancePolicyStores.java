package com.acme.finance.fpna.variance.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VariancePolicyStores {
    private VariancePolicyStores() {}

    public static VariancePolicyStore newMemoryVariancePolicyStore() {
        return new MemoryVariancePolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static VariancePolicyStore newCachedVariancePolicyStore(VariancePolicyStore inner, int ttl, Clock clock) {
        return new CachedVariancePolicyStore(inner, Caches.<VariancePolicy>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<VariancePolicy> findVariancePolicies(VariancePolicyStore store, VariancePolicyQuery query) {
        return query.apply(store.list());
    }
}
