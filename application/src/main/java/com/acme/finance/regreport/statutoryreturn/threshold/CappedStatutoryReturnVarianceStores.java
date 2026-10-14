package com.acme.finance.regreport.statutoryreturn.threshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedStatutoryReturnVarianceStores {
    private CappedStatutoryReturnVarianceStores() {}

    public static CappedStatutoryReturnVarianceStore newMemoryCappedStatutoryReturnVarianceStore() {
        return new MemoryCappedStatutoryReturnVarianceStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedStatutoryReturnVarianceStore newCachedCappedStatutoryReturnVarianceStore(CappedStatutoryReturnVarianceStore inner, int ttl, Clock clock) {
        return new CachedCappedStatutoryReturnVarianceStore(
                inner,
                Caches.<CappedStatutoryReturnVariance>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<CappedStatutoryReturnVariance> findCappedStatutoryReturnVariances(CappedStatutoryReturnVarianceStore store, CappedStatutoryReturnVarianceQuery query) {
        return query.apply(store.list());
    }
}
