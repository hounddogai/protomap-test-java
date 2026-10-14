package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalLiquidityMappingStores {
    private GlobalLiquidityMappingStores() {}

    public static GlobalLiquidityMappingStore newMemoryGlobalLiquidityMappingStore() {
        return new MemoryGlobalLiquidityMappingStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalLiquidityMappingStore newCachedGlobalLiquidityMappingStore(GlobalLiquidityMappingStore inner, int ttl, Clock clock) {
        return new CachedGlobalLiquidityMappingStore(
                inner,
                Caches.<GlobalLiquidityMapping>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<GlobalLiquidityMapping> findGlobalLiquidityMappings(GlobalLiquidityMappingStore store, GlobalLiquidityMappingQuery query) {
        return query.apply(store.list());
    }
}
