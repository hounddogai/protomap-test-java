package com.acme.finance.leasing.remeasurement.agreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RemeasurementProfileStores {
    private RemeasurementProfileStores() {}

    public static RemeasurementProfileStore newMemoryRemeasurementProfileStore() {
        return new MemoryRemeasurementProfileStore(new HashMap<>(), new ArrayList<>());
    }

    public static RemeasurementProfileStore newCachedRemeasurementProfileStore(RemeasurementProfileStore inner, int ttl, Clock clock) {
        return new CachedRemeasurementProfileStore(
                inner,
                Caches.<RemeasurementProfile>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<RemeasurementProfile> findRemeasurementProfiles(RemeasurementProfileStore store, RemeasurementProfileQuery query) {
        return query.apply(store.list());
    }
}
