package com.acme.finance.regreport.statutoryreturn.cycle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedStatutoryReturnCycleStores {
    private WeightedStatutoryReturnCycleStores() {}

    public static WeightedStatutoryReturnCycleStore newMemoryWeightedStatutoryReturnCycleStore() {
        return new MemoryWeightedStatutoryReturnCycleStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedStatutoryReturnCycleStore newCachedWeightedStatutoryReturnCycleStore(WeightedStatutoryReturnCycleStore inner, int ttl, Clock clock) {
        return new CachedWeightedStatutoryReturnCycleStore(
                inner,
                Caches.<WeightedStatutoryReturnCycle>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<WeightedStatutoryReturnCycle> findWeightedStatutoryReturnCycles(WeightedStatutoryReturnCycleStore store, WeightedStatutoryReturnCycleQuery query) {
        return query.apply(store.list());
    }
}
