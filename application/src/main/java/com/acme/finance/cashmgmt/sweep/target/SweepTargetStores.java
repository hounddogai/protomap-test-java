package com.acme.finance.cashmgmt.sweep.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SweepTargetStores {
    private SweepTargetStores() {}

    public static SweepTargetStore newMemorySweepTargetStore() {
        return new MemorySweepTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static SweepTargetStore newCachedSweepTargetStore(SweepTargetStore inner, int ttl, Clock clock) {
        return new CachedSweepTargetStore(inner, Caches.<SweepTarget>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<SweepTarget> findSweepTargets(SweepTargetStore store, SweepTargetQuery query) {
        return query.apply(store.list());
    }
}
