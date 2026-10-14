package com.acme.finance.credit.collateral.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingCollateralSegmentStores {
    private PendingCollateralSegmentStores() {}

    public static PendingCollateralSegmentStore newMemoryPendingCollateralSegmentStore() {
        return new MemoryPendingCollateralSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingCollateralSegmentStore newCachedPendingCollateralSegmentStore(PendingCollateralSegmentStore inner, int ttl, Clock clock) {
        return new CachedPendingCollateralSegmentStore(
                inner,
                Caches.<PendingCollateralSegment>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<PendingCollateralSegment> findPendingCollateralSegments(PendingCollateralSegmentStore store, PendingCollateralSegmentQuery query) {
        return query.apply(store.list());
    }
}
