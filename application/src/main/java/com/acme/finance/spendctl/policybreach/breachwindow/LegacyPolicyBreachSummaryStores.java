package com.acme.finance.spendctl.policybreach.breachwindow;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyPolicyBreachSummaryStores {
    private LegacyPolicyBreachSummaryStores() {}

    public static LegacyPolicyBreachSummaryStore newMemoryLegacyPolicyBreachSummaryStore() {
        return new MemoryLegacyPolicyBreachSummaryStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyPolicyBreachSummaryStore newCachedLegacyPolicyBreachSummaryStore(LegacyPolicyBreachSummaryStore inner, int ttl, Clock clock) {
        return new CachedLegacyPolicyBreachSummaryStore(
                inner,
                Caches.<LegacyPolicyBreachSummary>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<LegacyPolicyBreachSummary> findLegacyPolicyBreachSummaries(LegacyPolicyBreachSummaryStore store, LegacyPolicyBreachSummaryQuery query) {
        return query.apply(store.list());
    }
}
