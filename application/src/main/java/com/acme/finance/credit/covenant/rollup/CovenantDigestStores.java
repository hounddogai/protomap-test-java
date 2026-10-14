package com.acme.finance.credit.covenant.rollup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CovenantDigestStores {
    private CovenantDigestStores() {}

    public static CovenantDigestStore newMemoryCovenantDigestStore() {
        return new MemoryCovenantDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static CovenantDigestStore newCachedCovenantDigestStore(CovenantDigestStore inner, int ttl, Clock clock) {
        return new CachedCovenantDigestStore(inner, Caches.<CovenantDigest>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<CovenantDigest> findCovenantDigests(CovenantDigestStore store, CovenantDigestQuery query) {
        return query.apply(store.list());
    }
}
