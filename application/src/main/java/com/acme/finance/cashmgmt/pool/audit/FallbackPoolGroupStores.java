package com.acme.finance.cashmgmt.pool.audit;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class FallbackPoolGroupStores {
    private FallbackPoolGroupStores() {}

    public static FallbackPoolGroupStore newMemoryFallbackPoolGroupStore() {
        return new MemoryFallbackPoolGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static FallbackPoolGroupStore newCachedFallbackPoolGroupStore(FallbackPoolGroupStore inner, int ttl, Clock clock) {
        return new CachedFallbackPoolGroupStore(inner, Caches.<FallbackPoolGroup>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<FallbackPoolGroup> findFallbackPoolGroups(FallbackPoolGroupStore store, FallbackPoolGroupQuery query) {
        return query.apply(store.list());
    }
}
