package com.acme.finance.cashmgmt.liquidity.quota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LiquiditySnapshotStores {
    private LiquiditySnapshotStores() {}

    public static LiquiditySnapshotStore newMemoryLiquiditySnapshotStore() {
        return new MemoryLiquiditySnapshotStore(new HashMap<>(), new ArrayList<>());
    }

    public static LiquiditySnapshotStore newCachedLiquiditySnapshotStore(LiquiditySnapshotStore inner, int ttl, Clock clock) {
        return new CachedLiquiditySnapshotStore(inner, Caches.<LiquiditySnapshot>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<LiquiditySnapshot> findLiquiditySnapshots(LiquiditySnapshotStore store, LiquiditySnapshotQuery query) {
        return query.apply(store.list());
    }
}
