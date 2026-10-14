package com.acme.finance.leasing.rightofuse.assignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualRightOfUseAssignmentStores {
    private ManualRightOfUseAssignmentStores() {}

    public static ManualRightOfUseAssignmentStore newMemoryManualRightOfUseAssignmentStore() {
        return new MemoryManualRightOfUseAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualRightOfUseAssignmentStore newCachedManualRightOfUseAssignmentStore(ManualRightOfUseAssignmentStore inner, int ttl, Clock clock) {
        return new CachedManualRightOfUseAssignmentStore(
                inner,
                Caches.<ManualRightOfUseAssignment>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<ManualRightOfUseAssignment> findManualRightOfUseAssignments(ManualRightOfUseAssignmentStore store, ManualRightOfUseAssignmentQuery query) {
        return query.apply(store.list());
    }
}
