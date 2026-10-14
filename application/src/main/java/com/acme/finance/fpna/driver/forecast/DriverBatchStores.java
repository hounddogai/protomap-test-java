package com.acme.finance.fpna.driver.forecast;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DriverBatchStores {
    private DriverBatchStores() {}

    public static DriverBatchStore newMemoryDriverBatchStore() {
        return new MemoryDriverBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static DriverBatchStore newCachedDriverBatchStore(DriverBatchStore inner, int ttl, Clock clock) {
        return new CachedDriverBatchStore(inner, Caches.<DriverBatch>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<DriverBatch> findDriverBatches(DriverBatchStore store, DriverBatchQuery query) {
        return query.apply(store.list());
    }
}
