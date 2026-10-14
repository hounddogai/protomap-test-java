package com.acme.finance.spendctl.spendlimit.overrideitem;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SpendLimitAssignmentStores {
    private SpendLimitAssignmentStores() {}

    public static SpendLimitAssignmentStore newMemorySpendLimitAssignmentStore() {
        return new MemorySpendLimitAssignmentStore(new HashMap<>(), new ArrayList<>());
    }

    public static SpendLimitAssignmentStore newCachedSpendLimitAssignmentStore(SpendLimitAssignmentStore inner, int ttl, Clock clock) {
        return new CachedSpendLimitAssignmentStore(
                inner,
                Caches.<SpendLimitAssignment>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<SpendLimitAssignment> findSpendLimitAssignments(SpendLimitAssignmentStore store, SpendLimitAssignmentQuery query) {
        return query.apply(store.list());
    }
}
