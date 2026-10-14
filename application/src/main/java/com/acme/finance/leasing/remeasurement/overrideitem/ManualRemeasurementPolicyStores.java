package com.acme.finance.leasing.remeasurement.overrideitem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualRemeasurementPolicyStores {
    private ManualRemeasurementPolicyStores() {}

    public static ManualRemeasurementPolicyStore newMemoryManualRemeasurementPolicyStore() {
        return new MemoryManualRemeasurementPolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualRemeasurementPolicyStore newCachedManualRemeasurementPolicyStore(ManualRemeasurementPolicyStore inner, int ttl, Clock clock) {
        return new CachedManualRemeasurementPolicyStore(
                inner,
                Caches.<ManualRemeasurementPolicy>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<ManualRemeasurementPolicy> findManualRemeasurementPolicies(ManualRemeasurementPolicyStore store, ManualRemeasurementPolicyQuery query) {
        return query.apply(store.list());
    }
}
