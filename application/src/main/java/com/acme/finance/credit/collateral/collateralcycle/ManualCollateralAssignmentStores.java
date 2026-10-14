package com.acme.finance.credit.collateral.collateralcycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualCollateralAssignmentStores {
    private ManualCollateralAssignmentStores() {}

    public static ManualCollateralAssignmentStore newMemoryManualCollateralAssignmentStore() {
        return new MemoryManualCollateralAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualCollateralAssignmentStore newCachedManualCollateralAssignmentStore(ManualCollateralAssignmentStore inner, int ttl, Clock clock) {
        return new CachedManualCollateralAssignmentStore(
                inner,
                Caches.<ManualCollateralAssignment>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<ManualCollateralAssignment> findManualCollateralAssignments(ManualCollateralAssignmentStore store, ManualCollateralAssignmentQuery query) {
        return query.apply(store.list());
    }
}
