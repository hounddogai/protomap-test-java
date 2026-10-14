package com.acme.finance.taxops.taxreturn.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TaxReturnCycleStores {
    private TaxReturnCycleStores() {}

    public static TaxReturnCycleStore newMemoryTaxReturnCycleStore() {
        return new MemoryTaxReturnCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static TaxReturnCycleStore newCachedTaxReturnCycleStore(TaxReturnCycleStore inner, int ttl, Clock clock) {
        return new CachedTaxReturnCycleStore(inner, Caches.<TaxReturnCycle>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<TaxReturnCycle> findTaxReturnCycles(TaxReturnCycleStore store, TaxReturnCycleQuery query) {
        return query.apply(store.list());
    }
}
