package com.acme.finance.credit.collateral.segment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CollateralSummaryStores {
    private CollateralSummaryStores() {}

    public static CollateralSummaryStore newMemoryCollateralSummaryStore() {
        return new MemoryCollateralSummaryStore(new HashMap<>(), new ArrayList<>());
    }

    public static CollateralSummaryStore newCachedCollateralSummaryStore(CollateralSummaryStore inner, int ttl, Clock clock) {
        return new CachedCollateralSummaryStore(inner, Caches.<CollateralSummary>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<CollateralSummary> findCollateralSummaries(CollateralSummaryStore store, CollateralSummaryQuery query) {
        return query.apply(store.list());
    }
}
