package com.acme.finance.investor.capitalcall.callcycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RegionalCapitalCallCycleStores {
    private RegionalCapitalCallCycleStores() {}

    public static RegionalCapitalCallCycleStore newMemoryRegionalCapitalCallCycleStore() {
        return new MemoryRegionalCapitalCallCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static RegionalCapitalCallCycleStore newCachedRegionalCapitalCallCycleStore(RegionalCapitalCallCycleStore inner, int ttl, Clock clock) {
        return new CachedRegionalCapitalCallCycleStore(
                inner,
                Caches.<RegionalCapitalCallCycle>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<RegionalCapitalCallCycle> findRegionalCapitalCallCycles(RegionalCapitalCallCycleStore store, RegionalCapitalCallCycleQuery query) {
        return query.apply(store.list());
    }
}
