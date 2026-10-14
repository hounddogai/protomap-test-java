package com.acme.finance.spendctl.policybreach.plan;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedPolicyBreachOverrideStores {
    private BatchedPolicyBreachOverrideStores() {}

    public static BatchedPolicyBreachOverrideStore newMemoryBatchedPolicyBreachOverrideStore() {
        return new MemoryBatchedPolicyBreachOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedPolicyBreachOverrideStore newCachedBatchedPolicyBreachOverrideStore(BatchedPolicyBreachOverrideStore inner, int ttl, Clock clock) {
        return new CachedBatchedPolicyBreachOverrideStore(
                inner,
                Caches.<BatchedPolicyBreachOverride>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<BatchedPolicyBreachOverride> findBatchedPolicyBreachOverrides(BatchedPolicyBreachOverrideStore store, BatchedPolicyBreachOverrideQuery query) {
        return query.apply(store.list());
    }
}
