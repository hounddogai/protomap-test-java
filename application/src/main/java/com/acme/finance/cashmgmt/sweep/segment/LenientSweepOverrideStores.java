package com.acme.finance.cashmgmt.sweep.segment;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientSweepOverrideStores {
    private LenientSweepOverrideStores() {}

    public static LenientSweepOverrideStore newMemoryLenientSweepOverrideStore() {
        return new MemoryLenientSweepOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientSweepOverrideStore newCachedLenientSweepOverrideStore(LenientSweepOverrideStore inner, int ttl, Clock clock) {
        return new CachedLenientSweepOverrideStore(
                inner,
                Caches.<LenientSweepOverride>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<LenientSweepOverride> findLenientSweepOverrides(LenientSweepOverrideStore store, LenientSweepOverrideQuery query) {
        return query.apply(store.list());
    }
}
