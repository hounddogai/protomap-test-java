package com.acme.finance.closeops.elimination.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingEliminationDigestStores {
    private RollingEliminationDigestStores() {}

    public static RollingEliminationDigestStore newMemoryRollingEliminationDigestStore() {
        return new MemoryRollingEliminationDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingEliminationDigestStore newCachedRollingEliminationDigestStore(RollingEliminationDigestStore inner, int ttl, Clock clock) {
        return new CachedRollingEliminationDigestStore(
                inner,
                Caches.<RollingEliminationDigest>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<RollingEliminationDigest> findRollingEliminationDigests(RollingEliminationDigestStore store, RollingEliminationDigestQuery query) {
        return query.apply(store.list());
    }
}
