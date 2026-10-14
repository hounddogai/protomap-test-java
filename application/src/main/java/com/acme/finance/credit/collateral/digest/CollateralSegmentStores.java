package com.acme.finance.credit.collateral.digest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CollateralSegmentStores {
    private CollateralSegmentStores() {}

    public static CollateralSegmentStore newMemoryCollateralSegmentStore() {
        return new MemoryCollateralSegmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static CollateralSegmentStore newCachedCollateralSegmentStore(CollateralSegmentStore inner, int ttl, Clock clock) {
        return new CachedCollateralSegmentStore(inner, Caches.<CollateralSegment>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<CollateralSegment> findCollateralSegments(CollateralSegmentStore store, CollateralSegmentQuery query) {
        return query.apply(store.list());
    }
}
