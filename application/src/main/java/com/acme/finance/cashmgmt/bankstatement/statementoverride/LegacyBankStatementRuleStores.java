package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyBankStatementRuleStores {
    private LegacyBankStatementRuleStores() {}

    public static LegacyBankStatementRuleStore newMemoryLegacyBankStatementRuleStore() {
        return new MemoryLegacyBankStatementRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyBankStatementRuleStore newCachedLegacyBankStatementRuleStore(LegacyBankStatementRuleStore inner, int ttl, Clock clock) {
        return new CachedLegacyBankStatementRuleStore(
                inner,
                Caches.<LegacyBankStatementRule>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<LegacyBankStatementRule> findLegacyBankStatementRules(LegacyBankStatementRuleStore store, LegacyBankStatementRuleQuery query) {
        return query.apply(store.list());
    }
}
