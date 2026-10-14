package com.acme.finance.regreport.statutoryreturn.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StatutoryReturnRuleStores {
    private StatutoryReturnRuleStores() {}

    public static StatutoryReturnRuleStore newMemoryStatutoryReturnRuleStore() {
        return new MemoryStatutoryReturnRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static StatutoryReturnRuleStore newCachedStatutoryReturnRuleStore(StatutoryReturnRuleStore inner, int ttl, Clock clock) {
        return new CachedStatutoryReturnRuleStore(
                inner,
                Caches.<StatutoryReturnRule>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<StatutoryReturnRule> findStatutoryReturnRules(StatutoryReturnRuleStore store, StatutoryReturnRuleQuery query) {
        return query.apply(store.list());
    }
}
