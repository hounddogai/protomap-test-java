package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientSweepPolicyStores {
    private LenientSweepPolicyStores() {}

    public static LenientSweepPolicyStore newMemoryLenientSweepPolicyStore() {
        return new MemoryLenientSweepPolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientSweepPolicyStore newCachedLenientSweepPolicyStore(LenientSweepPolicyStore inner, int ttl, Clock clock) {
        return new CachedLenientSweepPolicyStore(inner, Caches.<LenientSweepPolicy>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<LenientSweepPolicy> findLenientSweepPolicies(LenientSweepPolicyStore store, LenientSweepPolicyQuery query) {
        return query.apply(store.list());
    }
}
