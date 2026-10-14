package com.acme.finance.leasing.amortization.amortizationrule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalAmortizationRuleStores {
    private RegionalAmortizationRuleStores() {}

    public static RegionalAmortizationRuleStore newMemoryRegionalAmortizationRuleStore() {
        return new MemoryRegionalAmortizationRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalAmortizationRuleStore newCachedRegionalAmortizationRuleStore(RegionalAmortizationRuleStore inner, int ttl, Clock clock) {
        return new CachedRegionalAmortizationRuleStore(
                inner,
                Caches.<RegionalAmortizationRule>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<RegionalAmortizationRule> findRegionalAmortizationRules(RegionalAmortizationRuleStore store, RegionalAmortizationRuleQuery query) {
        return query.apply(store.list());
    }
}
