package com.acme.finance.leasing.renewal.assignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RenewalAssignmentStores {
    private RenewalAssignmentStores() {}

    public static RenewalAssignmentStore newMemoryRenewalAssignmentStore() {
        return new MemoryRenewalAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static RenewalAssignmentStore newCachedRenewalAssignmentStore(RenewalAssignmentStore inner, int ttl, Clock clock) {
        return new CachedRenewalAssignmentStore(inner, Caches.<RenewalAssignment>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<RenewalAssignment> findRenewalAssignments(RenewalAssignmentStore store, RenewalAssignmentQuery query) {
        return query.apply(store.list());
    }
}
