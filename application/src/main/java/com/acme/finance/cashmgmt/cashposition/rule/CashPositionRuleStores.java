package com.acme.finance.cashmgmt.cashposition.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CashPositionRuleStores {
    private CashPositionRuleStores() {}

    public static CashPositionRuleStore newMemoryCashPositionRuleStore() {
        return new MemoryCashPositionRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static CashPositionRuleStore newCachedCashPositionRuleStore(CashPositionRuleStore inner, int ttl, Clock clock) {
        return new CachedCashPositionRuleStore(inner, Caches.<CashPositionRule>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<CashPositionRule> findCashPositionRules(CashPositionRuleStore store, CashPositionRuleQuery query) {
        return query.apply(store.list());
    }
}
