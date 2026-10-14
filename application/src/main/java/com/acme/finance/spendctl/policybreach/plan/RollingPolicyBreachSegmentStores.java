package com.acme.finance.spendctl.policybreach.plan;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingPolicyBreachSegmentStores {
    private RollingPolicyBreachSegmentStores() {}

    public static RollingPolicyBreachSegmentStore newMemoryRollingPolicyBreachSegmentStore() {
        return new MemoryRollingPolicyBreachSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingPolicyBreachSegmentStore newCachedRollingPolicyBreachSegmentStore(RollingPolicyBreachSegmentStore inner, int ttl, Clock clock) {
        return new CachedRollingPolicyBreachSegmentStore(
                inner,
                Caches.<RollingPolicyBreachSegment>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<RollingPolicyBreachSegment> findRollingPolicyBreachSegments(RollingPolicyBreachSegmentStore store, RollingPolicyBreachSegmentQuery query) {
        return query.apply(store.list());
    }
}
