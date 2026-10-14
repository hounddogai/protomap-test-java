package com.acme.finance.credit.creditline.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CreditLineRuleStores {
    private CreditLineRuleStores() {}

    public static CreditLineRuleStore newMemoryCreditLineRuleStore() {
        return new MemoryCreditLineRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static CreditLineRuleStore newCachedCreditLineRuleStore(CreditLineRuleStore inner, int ttl, Clock clock) {
        return new CachedCreditLineRuleStore(inner, Caches.<CreditLineRule>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<CreditLineRule> findCreditLineRules(CreditLineRuleStore store, CreditLineRuleQuery query) {
        return query.apply(store.list());
    }
}
