package com.acme.finance.cashmgmt.pool.notice;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PoolRequestStores {
    private PoolRequestStores() {}

    public static PoolRequestStore newMemoryPoolRequestStore() {
        return new MemoryPoolRequestStore(new HashMap<>(), new ArrayList<>());
    }

    public static PoolRequestStore newCachedPoolRequestStore(PoolRequestStore inner, int ttl, Clock clock) {
        return new CachedPoolRequestStore(inner, Caches.<PoolRequest>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<PoolRequest> findPoolRequests(PoolRequestStore store, PoolRequestQuery query) {
        return query.apply(store.list());
    }
}
