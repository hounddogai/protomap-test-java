package com.acme.finance.leasing.remeasurement.policy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RemeasurementPolicyStores {
    private RemeasurementPolicyStores() {}

    public static RemeasurementPolicyStore newMemoryRemeasurementPolicyStore() {
        return new MemoryRemeasurementPolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static RemeasurementPolicyStore newCachedRemeasurementPolicyStore(RemeasurementPolicyStore inner, int ttl, Clock clock) {
        return new CachedRemeasurementPolicyStore(
                inner,
                Caches.<RemeasurementPolicy>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<RemeasurementPolicy> findRemeasurementPolicies(RemeasurementPolicyStore store, RemeasurementPolicyQuery query) {
        return query.apply(store.list());
    }
}
