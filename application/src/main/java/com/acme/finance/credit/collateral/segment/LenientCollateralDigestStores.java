package com.acme.finance.credit.collateral.segment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientCollateralDigestStores {
    private LenientCollateralDigestStores() {}

    public static LenientCollateralDigestStore newMemoryLenientCollateralDigestStore() {
        return new MemoryLenientCollateralDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientCollateralDigestStore newCachedLenientCollateralDigestStore(LenientCollateralDigestStore inner, int ttl, Clock clock) {
        return new CachedLenientCollateralDigestStore(
                inner,
                Caches.<LenientCollateralDigest>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<LenientCollateralDigest> findLenientCollateralDigests(LenientCollateralDigestStore store, LenientCollateralDigestQuery query) {
        return query.apply(store.list());
    }
}
