package com.acme.finance.closeops.accrual.ledger;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedAccrualRuleStores {
    private CappedAccrualRuleStores() {}

    public static CappedAccrualRuleStore newMemoryCappedAccrualRuleStore() {
        return new MemoryCappedAccrualRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedAccrualRuleStore newCachedCappedAccrualRuleStore(CappedAccrualRuleStore inner, int ttl, Clock clock) {
        return new CachedCappedAccrualRuleStore(inner, Caches.<CappedAccrualRule>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<CappedAccrualRule> findCappedAccrualRules(CappedAccrualRuleStore store, CappedAccrualRuleQuery query) {
        return query.apply(store.list());
    }
}
