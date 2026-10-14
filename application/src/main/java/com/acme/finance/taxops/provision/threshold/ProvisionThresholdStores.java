package com.acme.finance.taxops.provision.threshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ProvisionThresholdStores {
    private ProvisionThresholdStores() {}

    public static ProvisionThresholdStore newMemoryProvisionThresholdStore() {
        return new MemoryProvisionThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static ProvisionThresholdStore newCachedProvisionThresholdStore(ProvisionThresholdStore inner, int ttl, Clock clock) {
        return new CachedProvisionThresholdStore(inner, Caches.<ProvisionThreshold>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<ProvisionThreshold> findProvisionThresholds(ProvisionThresholdStore store, ProvisionThresholdQuery query) {
        return query.apply(store.list());
    }
}
