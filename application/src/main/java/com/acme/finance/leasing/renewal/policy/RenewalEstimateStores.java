package com.acme.finance.leasing.renewal.policy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RenewalEstimateStores {
    private RenewalEstimateStores() {}

    public static RenewalEstimateStore newMemoryRenewalEstimateStore() {
        return new MemoryRenewalEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static RenewalEstimateStore newCachedRenewalEstimateStore(RenewalEstimateStore inner, int ttl, Clock clock) {
        return new CachedRenewalEstimateStore(inner, Caches.<RenewalEstimate>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<RenewalEstimate> findRenewalEstimates(RenewalEstimateStore store, RenewalEstimateQuery query) {
        return query.apply(store.list());
    }
}
