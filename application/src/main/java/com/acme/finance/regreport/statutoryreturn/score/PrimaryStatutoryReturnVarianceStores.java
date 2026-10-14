package com.acme.finance.regreport.statutoryreturn.score;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryStatutoryReturnVarianceStores {
    private PrimaryStatutoryReturnVarianceStores() {}

    public static PrimaryStatutoryReturnVarianceStore newMemoryPrimaryStatutoryReturnVarianceStore() {
        return new MemoryPrimaryStatutoryReturnVarianceStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryStatutoryReturnVarianceStore newCachedPrimaryStatutoryReturnVarianceStore(PrimaryStatutoryReturnVarianceStore inner, int ttl, Clock clock) {
        return new CachedPrimaryStatutoryReturnVarianceStore(
                inner,
                Caches.<PrimaryStatutoryReturnVariance>newTtlCache(1024, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryStatutoryReturnVariance> findPrimaryStatutoryReturnVariances(PrimaryStatutoryReturnVarianceStore store, PrimaryStatutoryReturnVarianceQuery query) {
        return query.apply(store.list());
    }
}
