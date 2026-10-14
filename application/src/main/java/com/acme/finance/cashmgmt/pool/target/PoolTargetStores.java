package com.acme.finance.cashmgmt.pool.target;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PoolTargetStores {
    private PoolTargetStores() {}

    public static PoolTargetStore newMemoryPoolTargetStore() {
        return new MemoryPoolTargetStore(new HashMap<>(), new ArrayList<>());
    }

    public static PoolTargetStore newCachedPoolTargetStore(PoolTargetStore inner, int ttl, Clock clock) {
        return new CachedPoolTargetStore(inner, Caches.<PoolTarget>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<PoolTarget> findPoolTargets(PoolTargetStore store, PoolTargetQuery query) {
        return query.apply(store.list());
    }
}
