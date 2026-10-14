package com.acme.finance.credit.covenant.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CovenantAssignmentStores {
    private CovenantAssignmentStores() {}

    public static CovenantAssignmentStore newMemoryCovenantAssignmentStore() {
        return new MemoryCovenantAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static CovenantAssignmentStore newCachedCovenantAssignmentStore(CovenantAssignmentStore inner, int ttl, Clock clock) {
        return new CachedCovenantAssignmentStore(inner, Caches.<CovenantAssignment>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<CovenantAssignment> findCovenantAssignments(CovenantAssignmentStore store, CovenantAssignmentQuery query) {
        return query.apply(store.list());
    }
}
