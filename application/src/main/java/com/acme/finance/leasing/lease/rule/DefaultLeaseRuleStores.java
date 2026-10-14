package com.acme.finance.leasing.lease.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultLeaseRuleStores {
    private DefaultLeaseRuleStores() {}

    public static DefaultLeaseRuleStore newMemoryDefaultLeaseRuleStore() {
        return new MemoryDefaultLeaseRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultLeaseRuleStore newCachedDefaultLeaseRuleStore(DefaultLeaseRuleStore inner, int ttl, Clock clock) {
        return new CachedDefaultLeaseRuleStore(inner, Caches.<DefaultLeaseRule>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<DefaultLeaseRule> findDefaultLeaseRules(DefaultLeaseRuleStore store, DefaultLeaseRuleQuery query) {
        return query.apply(store.list());
    }
}
