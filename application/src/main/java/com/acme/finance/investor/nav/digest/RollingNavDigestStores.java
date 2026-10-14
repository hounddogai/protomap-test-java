package com.acme.finance.investor.nav.digest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingNavDigestStores {
    private RollingNavDigestStores() {}

    public static RollingNavDigestStore newMemoryRollingNavDigestStore() {
        return new MemoryRollingNavDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingNavDigestStore newCachedRollingNavDigestStore(RollingNavDigestStore inner, int ttl, Clock clock) {
        return new CachedRollingNavDigestStore(inner, Caches.<RollingNavDigest>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<RollingNavDigest> findRollingNavDigests(RollingNavDigestStore store, RollingNavDigestQuery query) {
        return query.apply(store.list());
    }
}
