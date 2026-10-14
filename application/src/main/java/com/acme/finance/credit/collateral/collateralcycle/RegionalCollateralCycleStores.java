package com.acme.finance.credit.collateral.collateralcycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalCollateralCycleStores {
    private RegionalCollateralCycleStores() {}

    public static RegionalCollateralCycleStore newMemoryRegionalCollateralCycleStore() {
        return new MemoryRegionalCollateralCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalCollateralCycleStore newCachedRegionalCollateralCycleStore(RegionalCollateralCycleStore inner, int ttl, Clock clock) {
        return new CachedRegionalCollateralCycleStore(
                inner,
                Caches.<RegionalCollateralCycle>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<RegionalCollateralCycle> findRegionalCollateralCycles(RegionalCollateralCycleStore store, RegionalCollateralCycleQuery query) {
        return query.apply(store.list());
    }
}
