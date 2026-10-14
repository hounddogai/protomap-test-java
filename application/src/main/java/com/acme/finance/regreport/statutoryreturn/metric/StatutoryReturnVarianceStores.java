package com.acme.finance.regreport.statutoryreturn.metric;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StatutoryReturnVarianceStores {
    private StatutoryReturnVarianceStores() {}

    public static StatutoryReturnVarianceStore newMemoryStatutoryReturnVarianceStore() {
        return new MemoryStatutoryReturnVarianceStore(new HashMap<>(), new ArrayList<>());
    }

    public static StatutoryReturnVarianceStore newCachedStatutoryReturnVarianceStore(StatutoryReturnVarianceStore inner, int ttl, Clock clock) {
        return new CachedStatutoryReturnVarianceStore(
                inner,
                Caches.<StatutoryReturnVariance>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<StatutoryReturnVariance> findStatutoryReturnVariances(StatutoryReturnVarianceStore store, StatutoryReturnVarianceQuery query) {
        return query.apply(store.list());
    }
}
