package com.acme.finance.credit.collateral.policy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalCollateralTargetStores {
    private RegionalCollateralTargetStores() {}

    public static RegionalCollateralTargetStore newMemoryRegionalCollateralTargetStore() {
        return new MemoryRegionalCollateralTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalCollateralTargetStore newCachedRegionalCollateralTargetStore(RegionalCollateralTargetStore inner, int ttl, Clock clock) {
        return new CachedRegionalCollateralTargetStore(
                inner,
                Caches.<RegionalCollateralTarget>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<RegionalCollateralTarget> findRegionalCollateralTargets(RegionalCollateralTargetStore store, RegionalCollateralTargetQuery query) {
        return query.apply(store.list());
    }
}
