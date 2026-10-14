package com.acme.finance.credit.collateral.policy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientCollateralExceptionStores {
    private LenientCollateralExceptionStores() {}

    public static LenientCollateralExceptionStore newMemoryLenientCollateralExceptionStore() {
        return new MemoryLenientCollateralExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientCollateralExceptionStore newCachedLenientCollateralExceptionStore(LenientCollateralExceptionStore inner, int ttl, Clock clock) {
        return new CachedLenientCollateralExceptionStore(
                inner,
                Caches.<LenientCollateralException>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<LenientCollateralException> findLenientCollateralExceptions(LenientCollateralExceptionStore store, LenientCollateralExceptionQuery query) {
        return query.apply(store.list());
    }
}
