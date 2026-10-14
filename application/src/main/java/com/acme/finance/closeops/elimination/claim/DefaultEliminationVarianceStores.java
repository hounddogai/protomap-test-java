package com.acme.finance.closeops.elimination.claim;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class DefaultEliminationVarianceStores {
    private DefaultEliminationVarianceStores() {}

    public static DefaultEliminationVarianceStore newMemoryDefaultEliminationVarianceStore() {
        return new MemoryDefaultEliminationVarianceStore(new HashMap<>(), new ArrayList<>());
    }

    public static DefaultEliminationVarianceStore newCachedDefaultEliminationVarianceStore(DefaultEliminationVarianceStore inner, int ttl, Clock clock) {
        return new CachedDefaultEliminationVarianceStore(
                inner,
                Caches.<DefaultEliminationVariance>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<DefaultEliminationVariance> findDefaultEliminationVariances(DefaultEliminationVarianceStore store, DefaultEliminationVarianceQuery query) {
        return query.apply(store.list());
    }
}
