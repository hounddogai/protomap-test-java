package com.acme.finance.cashmgmt.sweep.policy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveSweepPolicyStores {
    private AdaptiveSweepPolicyStores() {}

    public static AdaptiveSweepPolicyStore newMemoryAdaptiveSweepPolicyStore() {
        return new MemoryAdaptiveSweepPolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveSweepPolicyStore newCachedAdaptiveSweepPolicyStore(AdaptiveSweepPolicyStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveSweepPolicyStore(
                inner,
                Caches.<AdaptiveSweepPolicy>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<AdaptiveSweepPolicy> findAdaptiveSweepPolicies(AdaptiveSweepPolicyStore store, AdaptiveSweepPolicyQuery query) {
        return query.apply(store.list());
    }
}
