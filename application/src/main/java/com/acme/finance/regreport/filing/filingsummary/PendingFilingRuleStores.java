package com.acme.finance.regreport.filing.filingsummary;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingFilingRuleStores {
    private PendingFilingRuleStores() {}

    public static PendingFilingRuleStore newMemoryPendingFilingRuleStore() {
        return new MemoryPendingFilingRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingFilingRuleStore newCachedPendingFilingRuleStore(PendingFilingRuleStore inner, int ttl, Clock clock) {
        return new CachedPendingFilingRuleStore(inner, Caches.<PendingFilingRule>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<PendingFilingRule> findPendingFilingRules(PendingFilingRuleStore store, PendingFilingRuleQuery query) {
        return query.apply(store.list());
    }
}
