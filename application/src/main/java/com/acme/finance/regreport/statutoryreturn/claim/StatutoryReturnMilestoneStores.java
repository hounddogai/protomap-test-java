package com.acme.finance.regreport.statutoryreturn.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StatutoryReturnMilestoneStores {
    private StatutoryReturnMilestoneStores() {}

    public static StatutoryReturnMilestoneStore newMemoryStatutoryReturnMilestoneStore() {
        return new MemoryStatutoryReturnMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static StatutoryReturnMilestoneStore newCachedStatutoryReturnMilestoneStore(StatutoryReturnMilestoneStore inner, int ttl, Clock clock) {
        return new CachedStatutoryReturnMilestoneStore(
                inner,
                Caches.<StatutoryReturnMilestone>newTtlCache(128, ttl, clock),
                0,
                0);
    }

    public static List<StatutoryReturnMilestone> findStatutoryReturnMilestones(StatutoryReturnMilestoneStore store, StatutoryReturnMilestoneQuery query) {
        return query.apply(store.list());
    }
}
