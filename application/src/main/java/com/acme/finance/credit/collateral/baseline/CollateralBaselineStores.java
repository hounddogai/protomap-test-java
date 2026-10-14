package com.acme.finance.credit.collateral.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CollateralBaselineStores {
    private CollateralBaselineStores() {}

    public static CollateralBaselineStore newMemoryCollateralBaselineStore() {
        return new MemoryCollateralBaselineStore(new HashMap<>(), new ArrayList<>());
    }

    public static CollateralBaselineStore newCachedCollateralBaselineStore(CollateralBaselineStore inner, int ttl, Clock clock) {
        return new CachedCollateralBaselineStore(inner, Caches.<CollateralBaseline>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<CollateralBaseline> findCollateralBaselines(CollateralBaselineStore store, CollateralBaselineQuery query) {
        return query.apply(store.list());
    }
}
