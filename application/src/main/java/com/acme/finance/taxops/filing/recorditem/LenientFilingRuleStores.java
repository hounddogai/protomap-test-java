package com.acme.finance.taxops.filing.recorditem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientFilingRuleStores {
    private LenientFilingRuleStores() {}

    public static LenientFilingRuleStore newMemoryLenientFilingRuleStore() {
        return new MemoryLenientFilingRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientFilingRuleStore newCachedLenientFilingRuleStore(LenientFilingRuleStore inner, int ttl, Clock clock) {
        return new CachedLenientFilingRuleStore(inner, Caches.<LenientFilingRule>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<LenientFilingRule> findLenientFilingRules(LenientFilingRuleStore store, LenientFilingRuleQuery query) {
        return query.apply(store.list());
    }
}
