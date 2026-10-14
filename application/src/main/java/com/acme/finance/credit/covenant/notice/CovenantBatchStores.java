package com.acme.finance.credit.covenant.notice;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CovenantBatchStores {
    private CovenantBatchStores() {}

    public static CovenantBatchStore newMemoryCovenantBatchStore() {
        return new MemoryCovenantBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static CovenantBatchStore newCachedCovenantBatchStore(CovenantBatchStore inner, int ttl, Clock clock) {
        return new CachedCovenantBatchStore(inner, Caches.<CovenantBatch>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<CovenantBatch> findCovenantBatches(CovenantBatchStore store, CovenantBatchQuery query) {
        return query.apply(store.list());
    }
}
