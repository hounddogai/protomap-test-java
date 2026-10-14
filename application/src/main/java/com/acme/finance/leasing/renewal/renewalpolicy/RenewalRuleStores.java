package com.acme.finance.leasing.renewal.renewalpolicy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RenewalRuleStores {
    private RenewalRuleStores() {}

    public static RenewalRuleStore newMemoryRenewalRuleStore() {
        return new MemoryRenewalRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static RenewalRuleStore newCachedRenewalRuleStore(RenewalRuleStore inner, int ttl, Clock clock) {
        return new CachedRenewalRuleStore(inner, Caches.<RenewalRule>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<RenewalRule> findRenewalRules(RenewalRuleStore store, RenewalRuleQuery query) {
        return query.apply(store.list());
    }
}
