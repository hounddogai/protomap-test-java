package com.acme.finance.credit.exposure.policy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualExposurePolicyStores {
    private ManualExposurePolicyStores() {}

    public static ManualExposurePolicyStore newMemoryManualExposurePolicyStore() {
        return new MemoryManualExposurePolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualExposurePolicyStore newCachedManualExposurePolicyStore(ManualExposurePolicyStore inner, int ttl, Clock clock) {
        return new CachedManualExposurePolicyStore(
                inner,
                Caches.<ManualExposurePolicy>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<ManualExposurePolicy> findManualExposurePolicies(ManualExposurePolicyStore store, ManualExposurePolicyQuery query) {
        return query.apply(store.list());
    }
}
