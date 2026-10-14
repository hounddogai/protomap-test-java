package com.acme.finance.taxops.withholding.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WithholdingRuleStores {
    private WithholdingRuleStores() {}

    public static WithholdingRuleStore newMemoryWithholdingRuleStore() {
        return new MemoryWithholdingRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static WithholdingRuleStore newCachedWithholdingRuleStore(WithholdingRuleStore inner, int ttl, Clock clock) {
        return new CachedWithholdingRuleStore(inner, Caches.<WithholdingRule>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<WithholdingRule> findWithholdingRules(WithholdingRuleStore store, WithholdingRuleQuery query) {
        return query.apply(store.list());
    }
}
