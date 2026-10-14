package com.acme.finance.revrec.schedule.batch;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduleBatchStores {
    private ScheduleBatchStores() {}

    public static ScheduleBatchStore newMemoryScheduleBatchStore() {
        return new MemoryScheduleBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduleBatchStore newCachedScheduleBatchStore(ScheduleBatchStore inner, int ttl, Clock clock) {
        return new CachedScheduleBatchStore(inner, Caches.<ScheduleBatch>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ScheduleBatch> findScheduleBatches(ScheduleBatchStore store, ScheduleBatchQuery query) {
        return query.apply(store.list());
    }
}
