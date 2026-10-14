package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualLiquidityMetricStores {
    private ManualLiquidityMetricStores() {}

    public static ManualLiquidityMetricStore newMemoryManualLiquidityMetricStore() {
        return new MemoryManualLiquidityMetricStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualLiquidityMetricStore newCachedManualLiquidityMetricStore(ManualLiquidityMetricStore inner, int ttl, Clock clock) {
        return new CachedManualLiquidityMetricStore(
                inner,
                Caches.<ManualLiquidityMetric>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<ManualLiquidityMetric> findManualLiquidityMetrics(ManualLiquidityMetricStore store, ManualLiquidityMetricQuery query) {
        return query.apply(store.list());
    }
}
