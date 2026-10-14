package com.acme.finance.cashmgmt.sweep.policy;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimarySweepRuleStores {
    private PrimarySweepRuleStores() {}

    public static PrimarySweepRuleStore newMemoryPrimarySweepRuleStore() {
        return new MemoryPrimarySweepRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimarySweepRuleStore newCachedPrimarySweepRuleStore(PrimarySweepRuleStore inner, int ttl, Clock clock) {
        return new CachedPrimarySweepRuleStore(inner, Caches.<PrimarySweepRule>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<PrimarySweepRule> findPrimarySweepRules(PrimarySweepRuleStore store, PrimarySweepRuleQuery query) {
        return query.apply(store.list());
    }
}
