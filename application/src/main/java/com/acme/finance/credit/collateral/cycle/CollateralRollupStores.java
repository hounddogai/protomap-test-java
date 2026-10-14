package com.acme.finance.credit.collateral.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CollateralRollupStores {
    private CollateralRollupStores() {}

    public static CollateralRollupStore newMemoryCollateralRollupStore() {
        return new MemoryCollateralRollupStore(new HashMap<>(), new ArrayList<>());
    }

    public static CollateralRollupStore newCachedCollateralRollupStore(CollateralRollupStore inner, int ttl, Clock clock) {
        return new CachedCollateralRollupStore(inner, Caches.<CollateralRollup>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<CollateralRollup> findCollateralRollups(CollateralRollupStore store, CollateralRollupQuery query) {
        return query.apply(store.list());
    }
}
