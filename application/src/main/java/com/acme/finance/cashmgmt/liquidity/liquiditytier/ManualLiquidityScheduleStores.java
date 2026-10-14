package com.acme.finance.cashmgmt.liquidity.liquiditytier;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualLiquidityScheduleStores {
    private ManualLiquidityScheduleStores() {}

    public static ManualLiquidityScheduleStore newMemoryManualLiquidityScheduleStore() {
        return new MemoryManualLiquidityScheduleStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualLiquidityScheduleStore newCachedManualLiquidityScheduleStore(ManualLiquidityScheduleStore inner, int ttl, Clock clock) {
        return new CachedManualLiquidityScheduleStore(
                inner,
                Caches.<ManualLiquiditySchedule>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<ManualLiquiditySchedule> findManualLiquiditySchedules(ManualLiquidityScheduleStore store, ManualLiquidityScheduleQuery query) {
        return query.apply(store.list());
    }
}
