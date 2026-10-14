package com.acme.finance.credit.covenant.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CovenantBundleStores {
    private CovenantBundleStores() {}

    public static CovenantBundleStore newMemoryCovenantBundleStore() {
        return new MemoryCovenantBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static CovenantBundleStore newCachedCovenantBundleStore(CovenantBundleStore inner, int ttl, Clock clock) {
        return new CachedCovenantBundleStore(inner, Caches.<CovenantBundle>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<CovenantBundle> findCovenantBundles(CovenantBundleStore store, CovenantBundleQuery query) {
        return query.apply(store.list());
    }
}
