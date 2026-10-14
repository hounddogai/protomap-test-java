package com.acme.finance.cashmgmt.pool.slot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PoolDigestStores {
    private PoolDigestStores() {}

    public static PoolDigestStore newMemoryPoolDigestStore() {
        return new MemoryPoolDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static PoolDigestStore newCachedPoolDigestStore(PoolDigestStore inner, int ttl, Clock clock) {
        return new CachedPoolDigestStore(inner, Caches.<PoolDigest>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<PoolDigest> findPoolDigests(PoolDigestStore store, PoolDigestQuery query) {
        return query.apply(store.list());
    }
}
