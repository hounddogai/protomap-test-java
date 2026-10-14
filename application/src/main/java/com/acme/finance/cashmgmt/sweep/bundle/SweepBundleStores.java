package com.acme.finance.cashmgmt.sweep.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SweepBundleStores {
    private SweepBundleStores() {}

    public static SweepBundleStore newMemorySweepBundleStore() {
        return new MemorySweepBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static SweepBundleStore newCachedSweepBundleStore(SweepBundleStore inner, int ttl, Clock clock) {
        return new CachedSweepBundleStore(inner, Caches.<SweepBundle>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<SweepBundle> findSweepBundles(SweepBundleStore store, SweepBundleQuery query) {
        return query.apply(store.list());
    }
}
