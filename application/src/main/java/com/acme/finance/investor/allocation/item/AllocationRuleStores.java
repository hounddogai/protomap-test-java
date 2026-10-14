package com.acme.finance.investor.allocation.item;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AllocationRuleStores {
    private AllocationRuleStores() {}

    public static AllocationRuleStore newMemoryAllocationRuleStore() {
        return new MemoryAllocationRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static AllocationRuleStore newCachedAllocationRuleStore(AllocationRuleStore inner, int ttl, Clock clock) {
        return new CachedAllocationRuleStore(inner, Caches.<AllocationRule>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<AllocationRule> findAllocationRules(AllocationRuleStore store, AllocationRuleQuery query) {
        return query.apply(store.list());
    }
}
