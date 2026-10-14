package com.acme.finance.taxops.filing.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class GlobalFilingCycleStores {
    private GlobalFilingCycleStores() {}

    public static GlobalFilingCycleStore newMemoryGlobalFilingCycleStore() {
        return new MemoryGlobalFilingCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static GlobalFilingCycleStore newCachedGlobalFilingCycleStore(GlobalFilingCycleStore inner, int ttl, Clock clock) {
        return new CachedGlobalFilingCycleStore(inner, Caches.<GlobalFilingCycle>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<GlobalFilingCycle> findGlobalFilingCycles(GlobalFilingCycleStore store, GlobalFilingCycleQuery query) {
        return query.apply(store.list());
    }
}
