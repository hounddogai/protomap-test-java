package com.acme.finance.leasing.lease.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LeaseBatchStores {
    private LeaseBatchStores() {}

    public static LeaseBatchStore newMemoryLeaseBatchStore() {
        return new MemoryLeaseBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static LeaseBatchStore newCachedLeaseBatchStore(LeaseBatchStore inner, int ttl, Clock clock) {
        return new CachedLeaseBatchStore(inner, Caches.<LeaseBatch>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<LeaseBatch> findLeaseBatches(LeaseBatchStore store, LeaseBatchQuery query) {
        return query.apply(store.list());
    }
}
