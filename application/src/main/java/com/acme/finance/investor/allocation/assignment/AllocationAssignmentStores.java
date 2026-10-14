package com.acme.finance.investor.allocation.assignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AllocationAssignmentStores {
    private AllocationAssignmentStores() {}

    public static AllocationAssignmentStore newMemoryAllocationAssignmentStore() {
        return new MemoryAllocationAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static AllocationAssignmentStore newCachedAllocationAssignmentStore(AllocationAssignmentStore inner, int ttl, Clock clock) {
        return new CachedAllocationAssignmentStore(
                inner,
                Caches.<AllocationAssignment>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<AllocationAssignment> findAllocationAssignments(AllocationAssignmentStore store, AllocationAssignmentQuery query) {
        return query.apply(store.list());
    }
}
