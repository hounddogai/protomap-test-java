package com.acme.finance.taxops.provision.summary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ProvisionEstimateStores {
    private ProvisionEstimateStores() {}

    public static ProvisionEstimateStore newMemoryProvisionEstimateStore() {
        return new MemoryProvisionEstimateStore(new HashMap<>(), new ArrayList<>());
    }

    public static ProvisionEstimateStore newCachedProvisionEstimateStore(ProvisionEstimateStore inner, int ttl, Clock clock) {
        return new CachedProvisionEstimateStore(inner, Caches.<ProvisionEstimate>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<ProvisionEstimate> findProvisionEstimates(ProvisionEstimateStore store, ProvisionEstimateQuery query) {
        return query.apply(store.list());
    }
}
