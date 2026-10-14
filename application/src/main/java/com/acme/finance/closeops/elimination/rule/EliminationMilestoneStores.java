package com.acme.finance.closeops.elimination.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class EliminationMilestoneStores {
    private EliminationMilestoneStores() {}

    public static EliminationMilestoneStore newMemoryEliminationMilestoneStore() {
        return new MemoryEliminationMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static EliminationMilestoneStore newCachedEliminationMilestoneStore(EliminationMilestoneStore inner, int ttl, Clock clock) {
        return new CachedEliminationMilestoneStore(
                inner,
                Caches.<EliminationMilestone>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<EliminationMilestone> findEliminationMilestones(EliminationMilestoneStore store, EliminationMilestoneQuery query) {
        return query.apply(store.list());
    }
}
