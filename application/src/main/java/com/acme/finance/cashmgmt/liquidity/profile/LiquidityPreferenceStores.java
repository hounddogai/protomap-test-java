package com.acme.finance.cashmgmt.liquidity.profile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LiquidityPreferenceStores {
    private LiquidityPreferenceStores() {}

    public static LiquidityPreferenceStore newMemoryLiquidityPreferenceStore() {
        return new MemoryLiquidityPreferenceStore(new HashMap<>(), new ArrayList<>());
    }

    public static LiquidityPreferenceStore newCachedLiquidityPreferenceStore(LiquidityPreferenceStore inner, int ttl, Clock clock) {
        return new CachedLiquidityPreferenceStore(inner, Caches.<LiquidityPreference>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<LiquidityPreference> findLiquidityPreferences(LiquidityPreferenceStore store, LiquidityPreferenceQuery query) {
        return query.apply(store.list());
    }
}
