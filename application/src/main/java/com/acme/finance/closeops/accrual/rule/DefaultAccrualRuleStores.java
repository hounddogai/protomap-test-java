package com.acme.finance.closeops.accrual.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultAccrualRuleStores {
    private DefaultAccrualRuleStores() {}

    public static DefaultAccrualRuleStore newMemoryDefaultAccrualRuleStore() {
        return new MemoryDefaultAccrualRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultAccrualRuleStore newCachedDefaultAccrualRuleStore(DefaultAccrualRuleStore inner, int ttl, Clock clock) {
        return new CachedDefaultAccrualRuleStore(inner, Caches.<DefaultAccrualRule>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<DefaultAccrualRule> findDefaultAccrualRules(DefaultAccrualRuleStore store, DefaultAccrualRuleQuery query) {
        return query.apply(store.list());
    }
}
