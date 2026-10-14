package com.acme.finance.credit.collateral.assignment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CollateralAssignmentStores {
    private CollateralAssignmentStores() {}

    public static CollateralAssignmentStore newMemoryCollateralAssignmentStore() {
        return new MemoryCollateralAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static CollateralAssignmentStore newCachedCollateralAssignmentStore(CollateralAssignmentStore inner, int ttl, Clock clock) {
        return new CachedCollateralAssignmentStore(
                inner,
                Caches.<CollateralAssignment>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<CollateralAssignment> findCollateralAssignments(CollateralAssignmentStore store, CollateralAssignmentQuery query) {
        return query.apply(store.list());
    }
}
