package com.acme.finance.leasing.lease.leasethreshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictLeaseCycleStores {
    private StrictLeaseCycleStores() {}

    public static StrictLeaseCycleStore newMemoryStrictLeaseCycleStore() {
        return new MemoryStrictLeaseCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictLeaseCycleStore newCachedStrictLeaseCycleStore(StrictLeaseCycleStore inner, int ttl, Clock clock) {
        return new CachedStrictLeaseCycleStore(inner, Caches.<StrictLeaseCycle>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<StrictLeaseCycle> findStrictLeaseCycles(StrictLeaseCycleStore store, StrictLeaseCycleQuery query) {
        return query.apply(store.list());
    }
}
