package com.acme.finance.leasing.lease.leaseplan;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedLeaseRuleStores {
    private WeightedLeaseRuleStores() {}

    public static WeightedLeaseRuleStore newMemoryWeightedLeaseRuleStore() {
        return new MemoryWeightedLeaseRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedLeaseRuleStore newCachedWeightedLeaseRuleStore(WeightedLeaseRuleStore inner, int ttl, Clock clock) {
        return new CachedWeightedLeaseRuleStore(inner, Caches.<WeightedLeaseRule>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<WeightedLeaseRule> findWeightedLeaseRules(WeightedLeaseRuleStore store, WeightedLeaseRuleQuery query) {
        return query.apply(store.list());
    }
}
