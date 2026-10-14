package com.acme.finance.spendctl.policybreach.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PolicyBreachSegmentStores {
    private PolicyBreachSegmentStores() {}

    public static PolicyBreachSegmentStore newMemoryPolicyBreachSegmentStore() {
        return new MemoryPolicyBreachSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static PolicyBreachSegmentStore newCachedPolicyBreachSegmentStore(PolicyBreachSegmentStore inner, int ttl, Clock clock) {
        return new CachedPolicyBreachSegmentStore(
                inner,
                Caches.<PolicyBreachSegment>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<PolicyBreachSegment> findPolicyBreachSegments(PolicyBreachSegmentStore store, PolicyBreachSegmentQuery query) {
        return query.apply(store.list());
    }
}
