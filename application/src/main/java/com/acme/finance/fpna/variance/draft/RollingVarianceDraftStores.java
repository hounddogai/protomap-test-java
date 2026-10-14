package com.acme.finance.fpna.variance.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RollingVarianceDraftStores {
    private RollingVarianceDraftStores() {}

    public static RollingVarianceDraftStore newMemoryRollingVarianceDraftStore() {
        return new MemoryRollingVarianceDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static RollingVarianceDraftStore newCachedRollingVarianceDraftStore(RollingVarianceDraftStore inner, int ttl, Clock clock) {
        return new CachedRollingVarianceDraftStore(
                inner,
                Caches.<RollingVarianceDraft>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<RollingVarianceDraft> findRollingVarianceDrafts(RollingVarianceDraftStore store, RollingVarianceDraftQuery query) {
        return query.apply(store.list());
    }
}
