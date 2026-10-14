package com.acme.finance.taxops.provision.provisionthreshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictProvisionThresholdStores {
    private StrictProvisionThresholdStores() {}

    public static StrictProvisionThresholdStore newMemoryStrictProvisionThresholdStore() {
        return new MemoryStrictProvisionThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictProvisionThresholdStore newCachedStrictProvisionThresholdStore(StrictProvisionThresholdStore inner, int ttl, Clock clock) {
        return new CachedStrictProvisionThresholdStore(
                inner,
                Caches.<StrictProvisionThreshold>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<StrictProvisionThreshold> findStrictProvisionThresholds(StrictProvisionThresholdStore store, StrictProvisionThresholdQuery query) {
        return query.apply(store.list());
    }
}
