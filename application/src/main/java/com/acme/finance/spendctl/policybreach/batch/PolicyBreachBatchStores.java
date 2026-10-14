package com.acme.finance.spendctl.policybreach.batch;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PolicyBreachBatchStores {
    private PolicyBreachBatchStores() {}

    public static PolicyBreachBatchStore newMemoryPolicyBreachBatchStore() {
        return new MemoryPolicyBreachBatchStore(new HashMap<>(), new ArrayList<>());
    }

    public static PolicyBreachBatchStore newCachedPolicyBreachBatchStore(PolicyBreachBatchStore inner, int ttl, Clock clock) {
        return new CachedPolicyBreachBatchStore(inner, Caches.<PolicyBreachBatch>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<PolicyBreachBatch> findPolicyBreachBatches(PolicyBreachBatchStore store, PolicyBreachBatchQuery query) {
        return query.apply(store.list());
    }
}
