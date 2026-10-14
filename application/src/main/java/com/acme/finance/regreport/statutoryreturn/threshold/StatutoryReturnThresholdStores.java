package com.acme.finance.regreport.statutoryreturn.threshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StatutoryReturnThresholdStores {
    private StatutoryReturnThresholdStores() {}

    public static StatutoryReturnThresholdStore newMemoryStatutoryReturnThresholdStore() {
        return new MemoryStatutoryReturnThresholdStore(new HashMap<>(), new ArrayList<>());
    }

    public static StatutoryReturnThresholdStore newCachedStatutoryReturnThresholdStore(StatutoryReturnThresholdStore inner, int ttl, Clock clock) {
        return new CachedStatutoryReturnThresholdStore(
                inner,
                Caches.<StatutoryReturnThreshold>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<StatutoryReturnThreshold> findStatutoryReturnThresholds(StatutoryReturnThresholdStore store, StatutoryReturnThresholdQuery query) {
        return query.apply(store.list());
    }
}
