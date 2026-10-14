package com.acme.finance.closeops.accrual.estimate;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AccrualEstimateStores {
    private AccrualEstimateStores() {}

    public static AccrualEstimateStore newMemoryAccrualEstimateStore() {
        return new MemoryAccrualEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static AccrualEstimateStore newCachedAccrualEstimateStore(AccrualEstimateStore inner, int ttl, Clock clock) {
        return new CachedAccrualEstimateStore(inner, Caches.<AccrualEstimate>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<AccrualEstimate> findAccrualEstimates(AccrualEstimateStore store, AccrualEstimateQuery query) {
        return query.apply(store.list());
    }
}
