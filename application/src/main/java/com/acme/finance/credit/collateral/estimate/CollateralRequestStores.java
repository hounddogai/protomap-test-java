package com.acme.finance.credit.collateral.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CollateralRequestStores {
    private CollateralRequestStores() {}

    public static CollateralRequestStore newMemoryCollateralRequestStore() {
        return new MemoryCollateralRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static CollateralRequestStore newCachedCollateralRequestStore(CollateralRequestStore inner, int ttl, Clock clock) {
        return new CachedCollateralRequestStore(inner, Caches.<CollateralRequest>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<CollateralRequest> findCollateralRequests(CollateralRequestStore store, CollateralRequestQuery query) {
        return query.apply(store.list());
    }
}
