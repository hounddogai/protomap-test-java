package com.acme.finance.cashmgmt.bankstatement.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class BankStatementRuleStores {
    private BankStatementRuleStores() {}

    public static BankStatementRuleStore newMemoryBankStatementRuleStore() {
        return new MemoryBankStatementRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static BankStatementRuleStore newCachedBankStatementRuleStore(BankStatementRuleStore inner, int ttl, Clock clock) {
        return new CachedBankStatementRuleStore(inner, Caches.<BankStatementRule>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<BankStatementRule> findBankStatementRules(BankStatementRuleStore store, BankStatementRuleQuery query) {
        return query.apply(store.list());
    }
}
