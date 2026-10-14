package com.acme.finance.credit.collateral.batch;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualCollateralSegmentStores {
    private ManualCollateralSegmentStores() {}

    public static ManualCollateralSegmentStore newMemoryManualCollateralSegmentStore() {
        return new MemoryManualCollateralSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualCollateralSegmentStore newCachedManualCollateralSegmentStore(ManualCollateralSegmentStore inner, int ttl, Clock clock) {
        return new CachedManualCollateralSegmentStore(
                inner,
                Caches.<ManualCollateralSegment>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<ManualCollateralSegment> findManualCollateralSegments(ManualCollateralSegmentStore store, ManualCollateralSegmentQuery query) {
        return query.apply(store.list());
    }
}
