package com.acme.finance.credit.limitbreach.snapshot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LimitBreachEstimateStores {
    private LimitBreachEstimateStores() {}

    public static LimitBreachEstimateStore newMemoryLimitBreachEstimateStore() {
        return new MemoryLimitBreachEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static LimitBreachEstimateStore newCachedLimitBreachEstimateStore(LimitBreachEstimateStore inner, int ttl, Clock clock) {
        return new CachedLimitBreachEstimateStore(
                inner,
                Caches.<LimitBreachEstimate>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<LimitBreachEstimate> findLimitBreachEstimates(LimitBreachEstimateStore store, LimitBreachEstimateQuery query) {
        return query.apply(store.list());
    }
}
