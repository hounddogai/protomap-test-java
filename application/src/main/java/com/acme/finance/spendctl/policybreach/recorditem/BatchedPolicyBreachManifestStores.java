package com.acme.finance.spendctl.policybreach.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedPolicyBreachManifestStores {
    private BatchedPolicyBreachManifestStores() {}

    public static BatchedPolicyBreachManifestStore newMemoryBatchedPolicyBreachManifestStore() {
        return new MemoryBatchedPolicyBreachManifestStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedPolicyBreachManifestStore newCachedBatchedPolicyBreachManifestStore(BatchedPolicyBreachManifestStore inner, int ttl, Clock clock) {
        return new CachedBatchedPolicyBreachManifestStore(
                inner,
                Caches.<BatchedPolicyBreachManifest>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<BatchedPolicyBreachManifest> findBatchedPolicyBreachManifests(BatchedPolicyBreachManifestStore store, BatchedPolicyBreachManifestQuery query) {
        return query.apply(store.list());
    }
}
