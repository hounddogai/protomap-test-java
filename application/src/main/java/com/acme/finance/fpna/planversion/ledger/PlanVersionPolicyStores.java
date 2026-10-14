package com.acme.finance.fpna.planversion.ledger;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PlanVersionPolicyStores {
    private PlanVersionPolicyStores() {}

    public static PlanVersionPolicyStore newMemoryPlanVersionPolicyStore() {
        return new MemoryPlanVersionPolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static PlanVersionPolicyStore newCachedPlanVersionPolicyStore(PlanVersionPolicyStore inner, int ttl, Clock clock) {
        return new CachedPlanVersionPolicyStore(inner, Caches.<PlanVersionPolicy>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<PlanVersionPolicy> findPlanVersionPolicies(PlanVersionPolicyStore store, PlanVersionPolicyQuery query) {
        return query.apply(store.list());
    }
}
