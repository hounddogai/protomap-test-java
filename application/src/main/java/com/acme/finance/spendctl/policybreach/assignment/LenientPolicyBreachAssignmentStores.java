package com.acme.finance.spendctl.policybreach.assignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientPolicyBreachAssignmentStores {
    private LenientPolicyBreachAssignmentStores() {}

    public static LenientPolicyBreachAssignmentStore newMemoryLenientPolicyBreachAssignmentStore() {
        return new MemoryLenientPolicyBreachAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientPolicyBreachAssignmentStore newCachedLenientPolicyBreachAssignmentStore(LenientPolicyBreachAssignmentStore inner, int ttl, Clock clock) {
        return new CachedLenientPolicyBreachAssignmentStore(
                inner,
                Caches.<LenientPolicyBreachAssignment>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<LenientPolicyBreachAssignment> findLenientPolicyBreachAssignments(LenientPolicyBreachAssignmentStore store, LenientPolicyBreachAssignmentQuery query) {
        return query.apply(store.list());
    }
}
