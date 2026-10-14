package com.acme.finance.credit.collateral.digest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CollateralProfileStores {
    private CollateralProfileStores() {}

    public static CollateralProfileStore newMemoryCollateralProfileStore() {
        return new MemoryCollateralProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static CollateralProfileStore newCachedCollateralProfileStore(CollateralProfileStore inner, int ttl, Clock clock) {
        return new CachedCollateralProfileStore(inner, Caches.<CollateralProfile>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<CollateralProfile> findCollateralProfiles(CollateralProfileStore store, CollateralProfileQuery query) {
        return query.apply(store.list());
    }
}
