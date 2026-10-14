package com.acme.finance.cashmgmt.liquidity.mapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalLiquidityCheckpointStores {
    private SeasonalLiquidityCheckpointStores() {}

    public static SeasonalLiquidityCheckpointStore newMemorySeasonalLiquidityCheckpointStore() {
        return new MemorySeasonalLiquidityCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalLiquidityCheckpointStore newCachedSeasonalLiquidityCheckpointStore(SeasonalLiquidityCheckpointStore inner, int ttl, Clock clock) {
        return new CachedSeasonalLiquidityCheckpointStore(
                inner,
                Caches.<SeasonalLiquidityCheckpoint>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalLiquidityCheckpoint> findSeasonalLiquidityCheckpoints(SeasonalLiquidityCheckpointStore store, SeasonalLiquidityCheckpointQuery query) {
        return query.apply(store.list());
    }
}
