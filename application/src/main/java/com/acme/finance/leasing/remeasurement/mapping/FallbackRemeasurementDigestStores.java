package com.acme.finance.leasing.remeasurement.mapping;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackRemeasurementDigestStores {
    private FallbackRemeasurementDigestStores() {}

    public static FallbackRemeasurementDigestStore newMemoryFallbackRemeasurementDigestStore() {
        return new MemoryFallbackRemeasurementDigestStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackRemeasurementDigestStore newCachedFallbackRemeasurementDigestStore(FallbackRemeasurementDigestStore inner, int ttl, Clock clock) {
        return new CachedFallbackRemeasurementDigestStore(
                inner,
                Caches.<FallbackRemeasurementDigest>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<FallbackRemeasurementDigest> findFallbackRemeasurementDigests(FallbackRemeasurementDigestStore store, FallbackRemeasurementDigestQuery query) {
        return query.apply(store.list());
    }
}
