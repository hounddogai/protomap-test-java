package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LiquiditySummaryStores {
    private LiquiditySummaryStores() {}

    public static LiquiditySummaryStore newMemoryLiquiditySummaryStore() {
        return new MemoryLiquiditySummaryStore(new HashMap<>(), new ArrayList<>());
    }

    public static LiquiditySummaryStore newCachedLiquiditySummaryStore(LiquiditySummaryStore inner, int ttl, Clock clock) {
        return new CachedLiquiditySummaryStore(inner, Caches.<LiquiditySummary>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<LiquiditySummary> findLiquiditySummaries(LiquiditySummaryStore store, LiquiditySummaryQuery query) {
        return query.apply(store.list());
    }
}
