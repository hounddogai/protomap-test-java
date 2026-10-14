package com.acme.finance.cashmgmt.liquidity.group;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyLiquidityThresholdStores {
    private LegacyLiquidityThresholdStores() {}

    public static LegacyLiquidityThresholdStore newMemoryLegacyLiquidityThresholdStore() {
        return new MemoryLegacyLiquidityThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyLiquidityThresholdStore newCachedLegacyLiquidityThresholdStore(LegacyLiquidityThresholdStore inner, int ttl, Clock clock) {
        return new CachedLegacyLiquidityThresholdStore(
                inner,
                Caches.<LegacyLiquidityThreshold>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<LegacyLiquidityThreshold> findLegacyLiquidityThresholds(LegacyLiquidityThresholdStore store, LegacyLiquidityThresholdQuery query) {
        return query.apply(store.list());
    }
}
