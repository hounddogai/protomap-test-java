package com.acme.finance.leasing.rightofuse.assignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyRightOfUseAssignmentStores {
    private LegacyRightOfUseAssignmentStores() {}

    public static LegacyRightOfUseAssignmentStore newMemoryLegacyRightOfUseAssignmentStore() {
        return new MemoryLegacyRightOfUseAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyRightOfUseAssignmentStore newCachedLegacyRightOfUseAssignmentStore(LegacyRightOfUseAssignmentStore inner, int ttl, Clock clock) {
        return new CachedLegacyRightOfUseAssignmentStore(
                inner,
                Caches.<LegacyRightOfUseAssignment>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<LegacyRightOfUseAssignment> findLegacyRightOfUseAssignments(LegacyRightOfUseAssignmentStore store, LegacyRightOfUseAssignmentQuery query) {
        return query.apply(store.list());
    }
}
