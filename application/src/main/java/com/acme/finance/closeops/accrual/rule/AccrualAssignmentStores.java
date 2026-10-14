package com.acme.finance.closeops.accrual.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AccrualAssignmentStores {
    private AccrualAssignmentStores() {}

    public static AccrualAssignmentStore newMemoryAccrualAssignmentStore() {
        return new MemoryAccrualAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static AccrualAssignmentStore newCachedAccrualAssignmentStore(AccrualAssignmentStore inner, int ttl, Clock clock) {
        return new CachedAccrualAssignmentStore(inner, Caches.<AccrualAssignment>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<AccrualAssignment> findAccrualAssignments(AccrualAssignmentStore store, AccrualAssignmentQuery query) {
        return query.apply(store.list());
    }
}
