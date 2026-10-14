package com.acme.finance.cashmgmt.sweep.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SweepRuleStores {
    private SweepRuleStores() {}

    public static SweepRuleStore newMemorySweepRuleStore() {
        return new MemorySweepRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static SweepRuleStore newCachedSweepRuleStore(SweepRuleStore inner, int ttl, Clock clock) {
        return new CachedSweepRuleStore(inner, Caches.<SweepRule>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<SweepRule> findSweepRules(SweepRuleStore store, SweepRuleQuery query) {
        return query.apply(store.list());
    }
}
