package com.acme.finance.leasing.amortization.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class AmortizationRuleStores {
    private AmortizationRuleStores() {}

    public static AmortizationRuleStore newMemoryAmortizationRuleStore() {
        return new MemoryAmortizationRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static AmortizationRuleStore newCachedAmortizationRuleStore(AmortizationRuleStore inner, int ttl, Clock clock) {
        return new CachedAmortizationRuleStore(inner, Caches.<AmortizationRule>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<AmortizationRule> findAmortizationRules(AmortizationRuleStore store, AmortizationRuleQuery query) {
        return query.apply(store.list());
    }
}
