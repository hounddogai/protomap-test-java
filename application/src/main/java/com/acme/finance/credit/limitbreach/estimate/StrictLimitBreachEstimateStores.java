package com.acme.finance.credit.limitbreach.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictLimitBreachEstimateStores {
    private StrictLimitBreachEstimateStores() {}

    public static StrictLimitBreachEstimateStore newMemoryStrictLimitBreachEstimateStore() {
        return new MemoryStrictLimitBreachEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictLimitBreachEstimateStore newCachedStrictLimitBreachEstimateStore(StrictLimitBreachEstimateStore inner, int ttl, Clock clock) {
        return new CachedStrictLimitBreachEstimateStore(
                inner,
                Caches.<StrictLimitBreachEstimate>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<StrictLimitBreachEstimate> findStrictLimitBreachEstimates(StrictLimitBreachEstimateStore store, StrictLimitBreachEstimateQuery query) {
        return query.apply(store.list());
    }
}
