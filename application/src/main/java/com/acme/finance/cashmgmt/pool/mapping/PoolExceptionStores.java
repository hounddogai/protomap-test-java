package com.acme.finance.cashmgmt.pool.mapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PoolExceptionStores {
    private PoolExceptionStores() {}

    public static PoolExceptionStore newMemoryPoolExceptionStore() {
        return new MemoryPoolExceptionStore(new HashMap<>(), new ArrayList<>());
    }

    public static PoolExceptionStore newCachedPoolExceptionStore(PoolExceptionStore inner, int ttl, Clock clock) {
        return new CachedPoolExceptionStore(inner, Caches.<PoolException>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<PoolException> findPoolExceptions(PoolExceptionStore store, PoolExceptionQuery query) {
        return query.apply(store.list());
    }
}
