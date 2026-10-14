package com.acme.finance.cashmgmt.liquidity.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LiquidityCheckpointStores {
    private LiquidityCheckpointStores() {}

    public static LiquidityCheckpointStore newMemoryLiquidityCheckpointStore() {
        return new MemoryLiquidityCheckpointStore(new HashMap<>(), new ArrayList<>());
    }

    public static LiquidityCheckpointStore newCachedLiquidityCheckpointStore(LiquidityCheckpointStore inner, int ttl, Clock clock) {
        return new CachedLiquidityCheckpointStore(
                inner,
                Caches.<LiquidityCheckpoint>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<LiquidityCheckpoint> findLiquidityCheckpoints(LiquidityCheckpointStore store, LiquidityCheckpointQuery query) {
        return query.apply(store.list());
    }
}
