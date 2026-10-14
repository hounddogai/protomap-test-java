package com.acme.finance.leasing.renewal.exception;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BatchedRenewalRuleStores {
    private BatchedRenewalRuleStores() {}

    public static BatchedRenewalRuleStore newMemoryBatchedRenewalRuleStore() {
        return new MemoryBatchedRenewalRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static BatchedRenewalRuleStore newCachedBatchedRenewalRuleStore(BatchedRenewalRuleStore inner, int ttl, Clock clock) {
        return new CachedBatchedRenewalRuleStore(inner, Caches.<BatchedRenewalRule>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<BatchedRenewalRule> findBatchedRenewalRules(BatchedRenewalRuleStore store, BatchedRenewalRuleQuery query) {
        return query.apply(store.list());
    }
}
