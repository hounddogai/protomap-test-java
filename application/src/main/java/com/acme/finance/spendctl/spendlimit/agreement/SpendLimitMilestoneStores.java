package com.acme.finance.spendctl.spendlimit.agreement;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SpendLimitMilestoneStores {
    private SpendLimitMilestoneStores() {}

    public static SpendLimitMilestoneStore newMemorySpendLimitMilestoneStore() {
        return new MemorySpendLimitMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static SpendLimitMilestoneStore newCachedSpendLimitMilestoneStore(SpendLimitMilestoneStore inner, int ttl, Clock clock) {
        return new CachedSpendLimitMilestoneStore(
                inner,
                Caches.<SpendLimitMilestone>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<SpendLimitMilestone> findSpendLimitMilestones(SpendLimitMilestoneStore store, SpendLimitMilestoneQuery query) {
        return query.apply(store.list());
    }
}
