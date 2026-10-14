package com.acme.finance.fpna.driver.milestone;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalDriverMilestoneStores {
    private RegionalDriverMilestoneStores() {}

    public static RegionalDriverMilestoneStore newMemoryRegionalDriverMilestoneStore() {
        return new MemoryRegionalDriverMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalDriverMilestoneStore newCachedRegionalDriverMilestoneStore(RegionalDriverMilestoneStore inner, int ttl, Clock clock) {
        return new CachedRegionalDriverMilestoneStore(
                inner,
                Caches.<RegionalDriverMilestone>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<RegionalDriverMilestone> findRegionalDriverMilestones(RegionalDriverMilestoneStore store, RegionalDriverMilestoneQuery query) {
        return query.apply(store.list());
    }
}
