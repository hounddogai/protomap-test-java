package com.acme.finance.taxops.provision.request;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingProvisionAssignmentStores {
    private RollingProvisionAssignmentStores() {}

    public static RollingProvisionAssignmentStore newMemoryRollingProvisionAssignmentStore() {
        return new MemoryRollingProvisionAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingProvisionAssignmentStore newCachedRollingProvisionAssignmentStore(RollingProvisionAssignmentStore inner, int ttl, Clock clock) {
        return new CachedRollingProvisionAssignmentStore(
                inner,
                Caches.<RollingProvisionAssignment>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<RollingProvisionAssignment> findRollingProvisionAssignments(RollingProvisionAssignmentStore store, RollingProvisionAssignmentQuery query) {
        return query.apply(store.list());
    }
}
