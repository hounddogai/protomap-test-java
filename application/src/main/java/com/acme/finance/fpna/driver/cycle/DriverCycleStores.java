package com.acme.finance.fpna.driver.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DriverCycleStores {
    private DriverCycleStores() {}

    public static DriverCycleStore newMemoryDriverCycleStore() {
        return new MemoryDriverCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static DriverCycleStore newCachedDriverCycleStore(DriverCycleStore inner, int ttl, Clock clock) {
        return new CachedDriverCycleStore(inner, Caches.<DriverCycle>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<DriverCycle> findDriverCycles(DriverCycleStore store, DriverCycleQuery query) {
        return query.apply(store.list());
    }
}
