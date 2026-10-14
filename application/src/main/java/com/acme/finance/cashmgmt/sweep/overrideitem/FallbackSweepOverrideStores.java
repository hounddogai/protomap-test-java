package com.acme.finance.cashmgmt.sweep.overrideitem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackSweepOverrideStores {
    private FallbackSweepOverrideStores() {}

    public static FallbackSweepOverrideStore newMemoryFallbackSweepOverrideStore() {
        return new MemoryFallbackSweepOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackSweepOverrideStore newCachedFallbackSweepOverrideStore(FallbackSweepOverrideStore inner, int ttl, Clock clock) {
        return new CachedFallbackSweepOverrideStore(
                inner,
                Caches.<FallbackSweepOverride>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<FallbackSweepOverride> findFallbackSweepOverrides(FallbackSweepOverrideStore store, FallbackSweepOverrideQuery query) {
        return query.apply(store.list());
    }
}
