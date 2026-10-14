package com.acme.finance.fpna.variance.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VarianceDraftStores {
    private VarianceDraftStores() {}

    public static VarianceDraftStore newMemoryVarianceDraftStore() {
        return new MemoryVarianceDraftStore(new HashMap<>(), new ArrayList<>());
    }

    public static VarianceDraftStore newCachedVarianceDraftStore(VarianceDraftStore inner, int ttl, Clock clock) {
        return new CachedVarianceDraftStore(inner, Caches.<VarianceDraft>newTtlCache(256, ttl, clock), 0, 0);
    }

    public static List<VarianceDraft> findVarianceDrafts(VarianceDraftStore store, VarianceDraftQuery query) {
        return query.apply(store.list());
    }
}
