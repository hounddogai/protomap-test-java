package com.acme.finance.credit.limitbreach.breachagreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientLimitBreachEstimateStores {
    private LenientLimitBreachEstimateStores() {}

    public static LenientLimitBreachEstimateStore newMemoryLenientLimitBreachEstimateStore() {
        return new MemoryLenientLimitBreachEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientLimitBreachEstimateStore newCachedLenientLimitBreachEstimateStore(LenientLimitBreachEstimateStore inner, int ttl, Clock clock) {
        return new CachedLenientLimitBreachEstimateStore(
                inner,
                Caches.<LenientLimitBreachEstimate>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<LenientLimitBreachEstimate> findLenientLimitBreachEstimates(LenientLimitBreachEstimateStore store, LenientLimitBreachEstimateQuery query) {
        return query.apply(store.list());
    }
}
