package com.acme.finance.cashmgmt.liquidity.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledLiquidityProfileStores {
    private ScheduledLiquidityProfileStores() {}

    public static ScheduledLiquidityProfileStore newMemoryScheduledLiquidityProfileStore() {
        return new MemoryScheduledLiquidityProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledLiquidityProfileStore newCachedScheduledLiquidityProfileStore(ScheduledLiquidityProfileStore inner, int ttl, Clock clock) {
        return new CachedScheduledLiquidityProfileStore(
                inner,
                Caches.<ScheduledLiquidityProfile>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<ScheduledLiquidityProfile> findScheduledLiquidityProfiles(ScheduledLiquidityProfileStore store, ScheduledLiquidityProfileQuery query) {
        return query.apply(store.list());
    }
}
