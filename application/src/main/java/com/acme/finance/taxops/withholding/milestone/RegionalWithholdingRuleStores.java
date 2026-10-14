package com.acme.finance.taxops.withholding.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalWithholdingRuleStores {
    private RegionalWithholdingRuleStores() {}

    public static RegionalWithholdingRuleStore newMemoryRegionalWithholdingRuleStore() {
        return new MemoryRegionalWithholdingRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalWithholdingRuleStore newCachedRegionalWithholdingRuleStore(RegionalWithholdingRuleStore inner, int ttl, Clock clock) {
        return new CachedRegionalWithholdingRuleStore(
                inner,
                Caches.<RegionalWithholdingRule>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<RegionalWithholdingRule> findRegionalWithholdingRules(RegionalWithholdingRuleStore store, RegionalWithholdingRuleQuery query) {
        return query.apply(store.list());
    }
}
