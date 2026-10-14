package com.acme.finance.cashmgmt.sweep.policy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SweepPolicyStores {
    private SweepPolicyStores() {}

    public static SweepPolicyStore newMemorySweepPolicyStore() {
        return new MemorySweepPolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static SweepPolicyStore newCachedSweepPolicyStore(SweepPolicyStore inner, int ttl, Clock clock) {
        return new CachedSweepPolicyStore(inner, Caches.<SweepPolicy>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<SweepPolicy> findSweepPolicies(SweepPolicyStore store, SweepPolicyQuery query) {
        return query.apply(store.list());
    }
}
