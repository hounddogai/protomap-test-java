package com.acme.finance.investor.distribution.proposal;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PendingDistributionRuleStores {
    private PendingDistributionRuleStores() {}

    public static PendingDistributionRuleStore newMemoryPendingDistributionRuleStore() {
        return new MemoryPendingDistributionRuleStore(new HashMap<>(), new ArrayList<>());
    }

    public static PendingDistributionRuleStore newCachedPendingDistributionRuleStore(PendingDistributionRuleStore inner, int ttl, Clock clock) {
        return new CachedPendingDistributionRuleStore(
                inner,
                Caches.<PendingDistributionRule>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<PendingDistributionRule> findPendingDistributionRules(PendingDistributionRuleStore store, PendingDistributionRuleQuery query) {
        return query.apply(store.list());
    }
}
