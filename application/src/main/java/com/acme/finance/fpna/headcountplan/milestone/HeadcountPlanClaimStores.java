package com.acme.finance.fpna.headcountplan.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class HeadcountPlanClaimStores {
    private HeadcountPlanClaimStores() {}

    public static HeadcountPlanClaimStore newMemoryHeadcountPlanClaimStore() {
        return new MemoryHeadcountPlanClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static HeadcountPlanClaimStore newCachedHeadcountPlanClaimStore(HeadcountPlanClaimStore inner, int ttl, Clock clock) {
        return new CachedHeadcountPlanClaimStore(inner, Caches.<HeadcountPlanClaim>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<HeadcountPlanClaim> findHeadcountPlanClaims(HeadcountPlanClaimStore store, HeadcountPlanClaimQuery query) {
        return query.apply(store.list());
    }
}
