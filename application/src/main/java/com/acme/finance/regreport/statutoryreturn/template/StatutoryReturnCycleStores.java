package com.acme.finance.regreport.statutoryreturn.template;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StatutoryReturnCycleStores {
    private StatutoryReturnCycleStores() {}

    public static StatutoryReturnCycleStore newMemoryStatutoryReturnCycleStore() {
        return new MemoryStatutoryReturnCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static StatutoryReturnCycleStore newCachedStatutoryReturnCycleStore(StatutoryReturnCycleStore inner, int ttl, Clock clock) {
        return new CachedStatutoryReturnCycleStore(
                inner,
                Caches.<StatutoryReturnCycle>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<StatutoryReturnCycle> findStatutoryReturnCycles(StatutoryReturnCycleStore store, StatutoryReturnCycleQuery query) {
        return query.apply(store.list());
    }
}
