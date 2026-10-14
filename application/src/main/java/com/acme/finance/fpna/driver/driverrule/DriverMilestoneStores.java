package com.acme.finance.fpna.driver.driverrule;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DriverMilestoneStores {
    private DriverMilestoneStores() {}

    public static DriverMilestoneStore newMemoryDriverMilestoneStore() {
        return new MemoryDriverMilestoneStore(new HashMap<>(), new ArrayList<>());
    }

    public static DriverMilestoneStore newCachedDriverMilestoneStore(DriverMilestoneStore inner, int ttl, Clock clock) {
        return new CachedDriverMilestoneStore(inner, Caches.<DriverMilestone>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<DriverMilestone> findDriverMilestones(DriverMilestoneStore store, DriverMilestoneQuery query) {
        return query.apply(store.list());
    }
}
