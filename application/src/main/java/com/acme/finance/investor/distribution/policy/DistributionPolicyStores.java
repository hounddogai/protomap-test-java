package com.acme.finance.investor.distribution.policy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DistributionPolicyStores {
    private DistributionPolicyStores() {}

    public static DistributionPolicyStore newMemoryDistributionPolicyStore() {
        return new MemoryDistributionPolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static DistributionPolicyStore newCachedDistributionPolicyStore(DistributionPolicyStore inner, int ttl, Clock clock) {
        return new CachedDistributionPolicyStore(inner, Caches.<DistributionPolicy>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<DistributionPolicy> findDistributionPolicies(DistributionPolicyStore store, DistributionPolicyQuery query) {
        return query.apply(store.list());
    }
}
