package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AdaptiveSweepGroupStores {
    private AdaptiveSweepGroupStores() {}

    public static AdaptiveSweepGroupStore newMemoryAdaptiveSweepGroupStore() {
        return new MemoryAdaptiveSweepGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static AdaptiveSweepGroupStore newCachedAdaptiveSweepGroupStore(AdaptiveSweepGroupStore inner, int ttl, Clock clock) {
        return new CachedAdaptiveSweepGroupStore(inner, Caches.<AdaptiveSweepGroup>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<AdaptiveSweepGroup> findAdaptiveSweepGroups(AdaptiveSweepGroupStore store, AdaptiveSweepGroupQuery query) {
        return query.apply(store.list());
    }
}
