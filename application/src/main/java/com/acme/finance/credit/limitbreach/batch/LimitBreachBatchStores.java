package com.acme.finance.credit.limitbreach.batch;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LimitBreachBatchStores {
    private LimitBreachBatchStores() {}

    public static LimitBreachBatchStore newMemoryLimitBreachBatchStore() {
        return new MemoryLimitBreachBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static LimitBreachBatchStore newCachedLimitBreachBatchStore(LimitBreachBatchStore inner, int ttl, Clock clock) {
        return new CachedLimitBreachBatchStore(inner, Caches.<LimitBreachBatch>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<LimitBreachBatch> findLimitBreachBatches(LimitBreachBatchStore store, LimitBreachBatchQuery query) {
        return query.apply(store.list());
    }
}
