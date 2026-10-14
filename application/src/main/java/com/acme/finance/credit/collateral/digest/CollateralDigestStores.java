package com.acme.finance.credit.collateral.digest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CollateralDigestStores {
    private CollateralDigestStores() {}

    public static CollateralDigestStore newMemoryCollateralDigestStore() {
        return new MemoryCollateralDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static CollateralDigestStore newCachedCollateralDigestStore(CollateralDigestStore inner, int ttl, Clock clock) {
        return new CachedCollateralDigestStore(inner, Caches.<CollateralDigest>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<CollateralDigest> findCollateralDigests(CollateralDigestStore store, CollateralDigestQuery query) {
        return query.apply(store.list());
    }
}
