package com.acme.finance.credit.collateral.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredCollateralTargetStores {
    private TieredCollateralTargetStores() {}

    public static TieredCollateralTargetStore newMemoryTieredCollateralTargetStore() {
        return new MemoryTieredCollateralTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredCollateralTargetStore newCachedTieredCollateralTargetStore(TieredCollateralTargetStore inner, int ttl, Clock clock) {
        return new CachedTieredCollateralTargetStore(
                inner,
                Caches.<TieredCollateralTarget>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<TieredCollateralTarget> findTieredCollateralTargets(TieredCollateralTargetStore store, TieredCollateralTargetQuery query) {
        return query.apply(store.list());
    }
}
