package com.acme.finance.fpna.variance.variancegroup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PrimaryVarianceGroupStores {
    private PrimaryVarianceGroupStores() {}

    public static PrimaryVarianceGroupStore newMemoryPrimaryVarianceGroupStore() {
        return new MemoryPrimaryVarianceGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static PrimaryVarianceGroupStore newCachedPrimaryVarianceGroupStore(PrimaryVarianceGroupStore inner, int ttl, Clock clock) {
        return new CachedPrimaryVarianceGroupStore(
                inner,
                Caches.<PrimaryVarianceGroup>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<PrimaryVarianceGroup> findPrimaryVarianceGroups(PrimaryVarianceGroupStore store, PrimaryVarianceGroupQuery query) {
        return query.apply(store.list());
    }
}
