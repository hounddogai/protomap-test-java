package com.acme.finance.credit.collateral.baseline;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CollateralCycleStores {
    private CollateralCycleStores() {}

    public static CollateralCycleStore newMemoryCollateralCycleStore() {
        return new MemoryCollateralCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static CollateralCycleStore newCachedCollateralCycleStore(CollateralCycleStore inner, int ttl, Clock clock) {
        return new CachedCollateralCycleStore(inner, Caches.<CollateralCycle>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<CollateralCycle> findCollateralCycles(CollateralCycleStore store, CollateralCycleQuery query) {
        return query.apply(store.list());
    }
}
