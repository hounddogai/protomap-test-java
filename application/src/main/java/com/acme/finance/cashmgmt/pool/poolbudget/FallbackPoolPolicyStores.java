package com.acme.finance.cashmgmt.pool.poolbudget;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackPoolPolicyStores {
    private FallbackPoolPolicyStores() {}

    public static FallbackPoolPolicyStore newMemoryFallbackPoolPolicyStore() {
        return new MemoryFallbackPoolPolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackPoolPolicyStore newCachedFallbackPoolPolicyStore(FallbackPoolPolicyStore inner, int ttl, Clock clock) {
        return new CachedFallbackPoolPolicyStore(inner, Caches.<FallbackPoolPolicy>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<FallbackPoolPolicy> findFallbackPoolPolicies(FallbackPoolPolicyStore store, FallbackPoolPolicyQuery query) {
        return query.apply(store.list());
    }
}
