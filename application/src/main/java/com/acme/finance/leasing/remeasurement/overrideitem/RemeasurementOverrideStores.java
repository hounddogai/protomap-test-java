package com.acme.finance.leasing.remeasurement.overrideitem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RemeasurementOverrideStores {
    private RemeasurementOverrideStores() {}

    public static RemeasurementOverrideStore newMemoryRemeasurementOverrideStore() {
        return new MemoryRemeasurementOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static RemeasurementOverrideStore newCachedRemeasurementOverrideStore(RemeasurementOverrideStore inner, int ttl, Clock clock) {
        return new CachedRemeasurementOverrideStore(
                inner,
                Caches.<RemeasurementOverride>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<RemeasurementOverride> findRemeasurementOverrides(RemeasurementOverrideStore store, RemeasurementOverrideQuery query) {
        return query.apply(store.list());
    }
}
