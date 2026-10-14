package com.acme.finance.leasing.remeasurement.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RemeasurementDigestStores {
    private RemeasurementDigestStores() {}

    public static RemeasurementDigestStore newMemoryRemeasurementDigestStore() {
        return new MemoryRemeasurementDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static RemeasurementDigestStore newCachedRemeasurementDigestStore(RemeasurementDigestStore inner, int ttl, Clock clock) {
        return new CachedRemeasurementDigestStore(
                inner,
                Caches.<RemeasurementDigest>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<RemeasurementDigest> findRemeasurementDigests(RemeasurementDigestStore store, RemeasurementDigestQuery query) {
        return query.apply(store.list());
    }
}
