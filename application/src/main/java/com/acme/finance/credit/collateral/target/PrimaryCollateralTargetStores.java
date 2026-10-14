package com.acme.finance.credit.collateral.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryCollateralTargetStores {
    private PrimaryCollateralTargetStores() {}

    public static PrimaryCollateralTargetStore newMemoryPrimaryCollateralTargetStore() {
        return new MemoryPrimaryCollateralTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryCollateralTargetStore newCachedPrimaryCollateralTargetStore(PrimaryCollateralTargetStore inner, int ttl, Clock clock) {
        return new CachedPrimaryCollateralTargetStore(
                inner,
                Caches.<PrimaryCollateralTarget>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryCollateralTarget> findPrimaryCollateralTargets(PrimaryCollateralTargetStore store, PrimaryCollateralTargetQuery query) {
        return query.apply(store.list());
    }
}
