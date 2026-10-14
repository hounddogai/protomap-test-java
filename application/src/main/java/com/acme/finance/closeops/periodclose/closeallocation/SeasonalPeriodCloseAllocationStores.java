package com.acme.finance.closeops.periodclose.closeallocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalPeriodCloseAllocationStores {
    private SeasonalPeriodCloseAllocationStores() {}

    public static SeasonalPeriodCloseAllocationStore newMemorySeasonalPeriodCloseAllocationStore() {
        return new MemorySeasonalPeriodCloseAllocationStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalPeriodCloseAllocationStore newCachedSeasonalPeriodCloseAllocationStore(SeasonalPeriodCloseAllocationStore inner, int ttl, Clock clock) {
        return new CachedSeasonalPeriodCloseAllocationStore(
                inner,
                Caches.<SeasonalPeriodCloseAllocation>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalPeriodCloseAllocation> findSeasonalPeriodCloseAllocations(SeasonalPeriodCloseAllocationStore store, SeasonalPeriodCloseAllocationQuery query) {
        return query.apply(store.list());
    }
}
