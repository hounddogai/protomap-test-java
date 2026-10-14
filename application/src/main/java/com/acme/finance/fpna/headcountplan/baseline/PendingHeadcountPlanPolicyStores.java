package com.acme.finance.fpna.headcountplan.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingHeadcountPlanPolicyStores {
    private PendingHeadcountPlanPolicyStores() {}

    public static PendingHeadcountPlanPolicyStore newMemoryPendingHeadcountPlanPolicyStore() {
        return new MemoryPendingHeadcountPlanPolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingHeadcountPlanPolicyStore newCachedPendingHeadcountPlanPolicyStore(PendingHeadcountPlanPolicyStore inner, int ttl, Clock clock) {
        return new CachedPendingHeadcountPlanPolicyStore(
                inner,
                Caches.<PendingHeadcountPlanPolicy>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<PendingHeadcountPlanPolicy> findPendingHeadcountPlanPolicies(PendingHeadcountPlanPolicyStore store, PendingHeadcountPlanPolicyQuery query) {
        return query.apply(store.list());
    }
}
