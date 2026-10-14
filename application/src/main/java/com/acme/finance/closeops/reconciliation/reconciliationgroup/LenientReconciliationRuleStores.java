package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientReconciliationRuleStores {
    private LenientReconciliationRuleStores() {}

    public static LenientReconciliationRuleStore newMemoryLenientReconciliationRuleStore() {
        return new MemoryLenientReconciliationRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientReconciliationRuleStore newCachedLenientReconciliationRuleStore(LenientReconciliationRuleStore inner, int ttl, Clock clock) {
        return new CachedLenientReconciliationRuleStore(
                inner,
                Caches.<LenientReconciliationRule>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<LenientReconciliationRule> findLenientReconciliationRules(LenientReconciliationRuleStore store, LenientReconciliationRuleQuery query) {
        return query.apply(store.list());
    }
}
