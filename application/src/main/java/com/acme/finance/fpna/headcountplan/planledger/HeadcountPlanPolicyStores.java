package com.acme.finance.fpna.headcountplan.planledger;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class HeadcountPlanPolicyStores {
    private HeadcountPlanPolicyStores() {}

    public static HeadcountPlanPolicyStore newMemoryHeadcountPlanPolicyStore() {
        return new MemoryHeadcountPlanPolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static HeadcountPlanPolicyStore newCachedHeadcountPlanPolicyStore(HeadcountPlanPolicyStore inner, int ttl, Clock clock) {
        return new CachedHeadcountPlanPolicyStore(inner, Caches.<HeadcountPlanPolicy>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<HeadcountPlanPolicy> findHeadcountPlanPolicies(HeadcountPlanPolicyStore store, HeadcountPlanPolicyQuery query) {
        return query.apply(store.list());
    }
}
