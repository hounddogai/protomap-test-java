package com.acme.finance.fpna.planversion.policy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackPlanVersionPolicyStores {
    private FallbackPlanVersionPolicyStores() {}

    public static FallbackPlanVersionPolicyStore newMemoryFallbackPlanVersionPolicyStore() {
        return new MemoryFallbackPlanVersionPolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackPlanVersionPolicyStore newCachedFallbackPlanVersionPolicyStore(FallbackPlanVersionPolicyStore inner, int ttl, Clock clock) {
        return new CachedFallbackPlanVersionPolicyStore(
                inner,
                Caches.<FallbackPlanVersionPolicy>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<FallbackPlanVersionPolicy> findFallbackPlanVersionPolicies(FallbackPlanVersionPolicyStore store, FallbackPlanVersionPolicyQuery query) {
        return query.apply(store.list());
    }
}
