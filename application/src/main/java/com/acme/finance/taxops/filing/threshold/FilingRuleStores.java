package com.acme.finance.taxops.filing.threshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FilingRuleStores {
    private FilingRuleStores() {}

    public static FilingRuleStore newMemoryFilingRuleStore() {
        return new MemoryFilingRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static FilingRuleStore newCachedFilingRuleStore(FilingRuleStore inner, int ttl, Clock clock) {
        return new CachedFilingRuleStore(inner, Caches.<FilingRule>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<FilingRule> findFilingRules(FilingRuleStore store, FilingRuleQuery query) {
        return query.apply(store.list());
    }
}
