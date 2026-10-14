package com.acme.finance.cashmgmt.pool.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingPoolDigestStores {
    private RollingPoolDigestStores() {}

    public static RollingPoolDigestStore newMemoryRollingPoolDigestStore() {
        return new MemoryRollingPoolDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingPoolDigestStore newCachedRollingPoolDigestStore(RollingPoolDigestStore inner, int ttl, Clock clock) {
        return new CachedRollingPoolDigestStore(inner, Caches.<RollingPoolDigest>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<RollingPoolDigest> findRollingPoolDigests(RollingPoolDigestStore store, RollingPoolDigestQuery query) {
        return query.apply(store.list());
    }
}
