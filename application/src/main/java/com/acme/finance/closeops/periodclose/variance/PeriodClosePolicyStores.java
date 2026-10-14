package com.acme.finance.closeops.periodclose.variance;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PeriodClosePolicyStores {
    private PeriodClosePolicyStores() {}

    public static PeriodClosePolicyStore newMemoryPeriodClosePolicyStore() {
        return new MemoryPeriodClosePolicyStore(new HashMap<>(), new ArrayList<>());
    }

    public static PeriodClosePolicyStore newCachedPeriodClosePolicyStore(PeriodClosePolicyStore inner, int ttl, Clock clock) {
        return new CachedPeriodClosePolicyStore(inner, Caches.<PeriodClosePolicy>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<PeriodClosePolicy> findPeriodClosePolicies(PeriodClosePolicyStore store, PeriodClosePolicyQuery query) {
        return query.apply(store.list());
    }
}
