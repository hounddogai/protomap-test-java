package com.acme.finance.closeops.accrual.accrualassignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryAccrualAssignmentStores {
    private PrimaryAccrualAssignmentStores() {}

    public static PrimaryAccrualAssignmentStore newMemoryPrimaryAccrualAssignmentStore() {
        return new MemoryPrimaryAccrualAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryAccrualAssignmentStore newCachedPrimaryAccrualAssignmentStore(PrimaryAccrualAssignmentStore inner, int ttl, Clock clock) {
        return new CachedPrimaryAccrualAssignmentStore(
                inner,
                Caches.<PrimaryAccrualAssignment>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryAccrualAssignment> findPrimaryAccrualAssignments(PrimaryAccrualAssignmentStore store, PrimaryAccrualAssignmentQuery query) {
        return query.apply(store.list());
    }
}
