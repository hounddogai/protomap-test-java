package com.acme.finance.leasing.rightofuse.segment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RightOfUseAssignmentStores {
    private RightOfUseAssignmentStores() {}

    public static RightOfUseAssignmentStore newMemoryRightOfUseAssignmentStore() {
        return new MemoryRightOfUseAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static RightOfUseAssignmentStore newCachedRightOfUseAssignmentStore(RightOfUseAssignmentStore inner, int ttl, Clock clock) {
        return new CachedRightOfUseAssignmentStore(
                inner,
                Caches.<RightOfUseAssignment>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<RightOfUseAssignment> findRightOfUseAssignments(RightOfUseAssignmentStore store, RightOfUseAssignmentQuery query) {
        return query.apply(store.list());
    }
}
