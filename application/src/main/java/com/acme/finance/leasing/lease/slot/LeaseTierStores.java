package com.acme.finance.leasing.lease.slot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LeaseTierStores {
    private LeaseTierStores() {}

    public static LeaseTierStore newMemoryLeaseTierStore() {
        return new MemoryLeaseTierStore(new HashMap<>(), new ArrayList<>());
    }

    public static LeaseTierStore newCachedLeaseTierStore(LeaseTierStore inner, int ttl, Clock clock) {
        return new CachedLeaseTierStore(inner, Caches.<LeaseTier>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<LeaseTier> findLeaseTiers(LeaseTierStore store, LeaseTierQuery query) {
        return query.apply(store.list());
    }
}
