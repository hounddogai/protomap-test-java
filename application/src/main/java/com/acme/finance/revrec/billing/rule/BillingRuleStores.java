package com.acme.finance.revrec.billing.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BillingRuleStores {
    private BillingRuleStores() {}

    public static BillingRuleStore newMemoryBillingRuleStore() {
        return new MemoryBillingRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static BillingRuleStore newCachedBillingRuleStore(BillingRuleStore inner, int ttl, Clock clock) {
        return new CachedBillingRuleStore(inner, Caches.<BillingRule>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<BillingRule> findBillingRules(BillingRuleStore store, BillingRuleQuery query) {
        return query.apply(store.list());
    }
}
