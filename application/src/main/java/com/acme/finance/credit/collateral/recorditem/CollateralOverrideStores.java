package com.acme.finance.credit.collateral.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CollateralOverrideStores {
    private CollateralOverrideStores() {}

    public static CollateralOverrideStore newMemoryCollateralOverrideStore() {
        return new MemoryCollateralOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static CollateralOverrideStore newCachedCollateralOverrideStore(CollateralOverrideStore inner, int ttl, Clock clock) {
        return new CachedCollateralOverrideStore(inner, Caches.<CollateralOverride>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<CollateralOverride> findCollateralOverrides(CollateralOverrideStore store, CollateralOverrideQuery query) {
        return query.apply(store.list());
    }
}
