package com.acme.finance.credit.collateral.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalCollateralCycleStores {
    private SeasonalCollateralCycleStores() {}

    public static SeasonalCollateralCycleStore newMemorySeasonalCollateralCycleStore() {
        return new MemorySeasonalCollateralCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalCollateralCycleStore newCachedSeasonalCollateralCycleStore(SeasonalCollateralCycleStore inner, int ttl, Clock clock) {
        return new CachedSeasonalCollateralCycleStore(
                inner,
                Caches.<SeasonalCollateralCycle>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalCollateralCycle> findSeasonalCollateralCycles(SeasonalCollateralCycleStore store, SeasonalCollateralCycleQuery query) {
        return query.apply(store.list());
    }
}
