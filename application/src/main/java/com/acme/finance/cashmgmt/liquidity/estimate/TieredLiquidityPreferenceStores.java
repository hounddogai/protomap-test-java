package com.acme.finance.cashmgmt.liquidity.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredLiquidityPreferenceStores {
    private TieredLiquidityPreferenceStores() {}

    public static TieredLiquidityPreferenceStore newMemoryTieredLiquidityPreferenceStore() {
        return new MemoryTieredLiquidityPreferenceStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredLiquidityPreferenceStore newCachedTieredLiquidityPreferenceStore(TieredLiquidityPreferenceStore inner, int ttl, Clock clock) {
        return new CachedTieredLiquidityPreferenceStore(
                inner,
                Caches.<TieredLiquidityPreference>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<TieredLiquidityPreference> findTieredLiquidityPreferences(TieredLiquidityPreferenceStore store, TieredLiquidityPreferenceQuery query) {
        return query.apply(store.list());
    }
}
