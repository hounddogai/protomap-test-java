package com.acme.finance.cashmgmt.liquidity.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LiquidityCycleStores {
    private LiquidityCycleStores() {}

    public static LiquidityCycleStore newMemoryLiquidityCycleStore() {
        return new MemoryLiquidityCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static LiquidityCycleStore newCachedLiquidityCycleStore(LiquidityCycleStore inner, int ttl, Clock clock) {
        return new CachedLiquidityCycleStore(inner, Caches.<LiquidityCycle>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<LiquidityCycle> findLiquidityCycles(LiquidityCycleStore store, LiquidityCycleQuery query) {
        return query.apply(store.list());
    }
}
