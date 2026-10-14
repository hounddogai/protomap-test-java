package com.acme.finance.cashmgmt.sweep.profile;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SweepGroupStores {
    private SweepGroupStores() {}

    public static SweepGroupStore newMemorySweepGroupStore() {
        return new MemorySweepGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static SweepGroupStore newCachedSweepGroupStore(SweepGroupStore inner, int ttl, Clock clock) {
        return new CachedSweepGroupStore(inner, Caches.<SweepGroup>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<SweepGroup> findSweepGroups(SweepGroupStore store, SweepGroupQuery query) {
        return query.apply(store.list());
    }
}
