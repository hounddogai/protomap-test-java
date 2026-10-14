package com.acme.finance.regreport.filing.reservation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FilingMilestoneStores {
    private FilingMilestoneStores() {}

    public static FilingMilestoneStore newMemoryFilingMilestoneStore() {
        return new MemoryFilingMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static FilingMilestoneStore newCachedFilingMilestoneStore(FilingMilestoneStore inner, int ttl, Clock clock) {
        return new CachedFilingMilestoneStore(inner, Caches.<FilingMilestone>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<FilingMilestone> findFilingMilestones(FilingMilestoneStore store, FilingMilestoneQuery query) {
        return query.apply(store.list());
    }
}
