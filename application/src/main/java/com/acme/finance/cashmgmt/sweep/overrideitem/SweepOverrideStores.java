package com.acme.finance.cashmgmt.sweep.overrideitem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SweepOverrideStores {
    private SweepOverrideStores() {}

    public static SweepOverrideStore newMemorySweepOverrideStore() {
        return new MemorySweepOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static SweepOverrideStore newCachedSweepOverrideStore(SweepOverrideStore inner, int ttl, Clock clock) {
        return new CachedSweepOverrideStore(inner, Caches.<SweepOverride>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<SweepOverride> findSweepOverrides(SweepOverrideStore store, SweepOverrideQuery query) {
        return query.apply(store.list());
    }
}
