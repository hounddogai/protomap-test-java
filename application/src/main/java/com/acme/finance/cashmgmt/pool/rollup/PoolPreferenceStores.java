package com.acme.finance.cashmgmt.pool.rollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PoolPreferenceStores {
    private PoolPreferenceStores() {}

    public static PoolPreferenceStore newMemoryPoolPreferenceStore() {
        return new MemoryPoolPreferenceStore(new HashMap<>(), new ArrayList<>());
    }

    public static PoolPreferenceStore newCachedPoolPreferenceStore(PoolPreferenceStore inner, int ttl, Clock clock) {
        return new CachedPoolPreferenceStore(inner, Caches.<PoolPreference>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<PoolPreference> findPoolPreferences(PoolPreferenceStore store, PoolPreferenceQuery query) {
        return query.apply(store.list());
    }
}
