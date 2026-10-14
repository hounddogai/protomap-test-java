package com.acme.finance.investor.capitalcall.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CapitalCallMilestoneStores {
    private CapitalCallMilestoneStores() {}

    public static CapitalCallMilestoneStore newMemoryCapitalCallMilestoneStore() {
        return new MemoryCapitalCallMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static CapitalCallMilestoneStore newCachedCapitalCallMilestoneStore(CapitalCallMilestoneStore inner, int ttl, Clock clock) {
        return new CachedCapitalCallMilestoneStore(
                inner,
                Caches.<CapitalCallMilestone>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<CapitalCallMilestone> findCapitalCallMilestones(CapitalCallMilestoneStore store, CapitalCallMilestoneQuery query) {
        return query.apply(store.list());
    }
}
