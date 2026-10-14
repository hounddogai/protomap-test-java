package com.acme.finance.leasing.remeasurement.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RemeasurementClaimStores {
    private RemeasurementClaimStores() {}

    public static RemeasurementClaimStore newMemoryRemeasurementClaimStore() {
        return new MemoryRemeasurementClaimStore(new HashMap<>(), new ArrayList<>());
    }

    public static RemeasurementClaimStore newCachedRemeasurementClaimStore(RemeasurementClaimStore inner, int ttl, Clock clock) {
        return new CachedRemeasurementClaimStore(inner, Caches.<RemeasurementClaim>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<RemeasurementClaim> findRemeasurementClaims(RemeasurementClaimStore store, RemeasurementClaimQuery query) {
        return query.apply(store.list());
    }
}
