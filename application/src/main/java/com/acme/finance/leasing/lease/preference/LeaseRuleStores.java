package com.acme.finance.leasing.lease.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LeaseRuleStores {
    private LeaseRuleStores() {}

    public static LeaseRuleStore newMemoryLeaseRuleStore() {
        return new MemoryLeaseRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static LeaseRuleStore newCachedLeaseRuleStore(LeaseRuleStore inner, int ttl, Clock clock) {
        return new CachedLeaseRuleStore(inner, Caches.<LeaseRule>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<LeaseRule> findLeaseRules(LeaseRuleStore store, LeaseRuleQuery query) {
        return query.apply(store.list());
    }
}
