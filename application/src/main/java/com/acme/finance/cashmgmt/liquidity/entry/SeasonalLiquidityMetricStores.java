package com.acme.finance.cashmgmt.liquidity.entry;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SeasonalLiquidityMetricStores {
    private SeasonalLiquidityMetricStores() {}

    public static SeasonalLiquidityMetricStore newMemorySeasonalLiquidityMetricStore() {
        return new MemorySeasonalLiquidityMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static SeasonalLiquidityMetricStore newCachedSeasonalLiquidityMetricStore(SeasonalLiquidityMetricStore inner, int ttl, Clock clock) {
        return new CachedSeasonalLiquidityMetricStore(
                inner,
                Caches.<SeasonalLiquidityMetric>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<SeasonalLiquidityMetric> findSeasonalLiquidityMetrics(SeasonalLiquidityMetricStore store, SeasonalLiquidityMetricQuery query) {
        return query.apply(store.list());
    }
}
