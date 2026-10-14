package com.acme.finance.closeops.consolidation.rule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ConsolidationMilestoneStores {
    private ConsolidationMilestoneStores() {}

    public static ConsolidationMilestoneStore newMemoryConsolidationMilestoneStore() {
        return new MemoryConsolidationMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static ConsolidationMilestoneStore newCachedConsolidationMilestoneStore(ConsolidationMilestoneStore inner, int ttl, Clock clock) {
        return new CachedConsolidationMilestoneStore(
                inner,
                Caches.<ConsolidationMilestone>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<ConsolidationMilestone> findConsolidationMilestones(ConsolidationMilestoneStore store, ConsolidationMilestoneQuery query) {
        return query.apply(store.list());
    }
}
