package com.acme.finance.cashmgmt.sweep.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalSweepBundleStores {
    private GlobalSweepBundleStores() {}

    public static GlobalSweepBundleStore newMemoryGlobalSweepBundleStore() {
        return new MemoryGlobalSweepBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalSweepBundleStore newCachedGlobalSweepBundleStore(GlobalSweepBundleStore inner, int ttl, Clock clock) {
        return new CachedGlobalSweepBundleStore(inner, Caches.<GlobalSweepBundle>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<GlobalSweepBundle> findGlobalSweepBundles(GlobalSweepBundleStore store, GlobalSweepBundleQuery query) {
        return query.apply(store.list());
    }
}
