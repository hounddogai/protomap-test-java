package com.acme.finance.credit.collateral.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CollateralTargetStores {
    private CollateralTargetStores() {}

    public static CollateralTargetStore newMemoryCollateralTargetStore() {
        return new MemoryCollateralTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static CollateralTargetStore newCachedCollateralTargetStore(CollateralTargetStore inner, int ttl, Clock clock) {
        return new CachedCollateralTargetStore(inner, Caches.<CollateralTarget>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<CollateralTarget> findCollateralTargets(CollateralTargetStore store, CollateralTargetQuery query) {
        return query.apply(store.list());
    }
}
