package com.acme.finance.cashmgmt.pool.notice;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class StrictPoolOverrideStores {
    private StrictPoolOverrideStores() {}

    public static StrictPoolOverrideStore newMemoryStrictPoolOverrideStore() {
        return new MemoryStrictPoolOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static StrictPoolOverrideStore newCachedStrictPoolOverrideStore(StrictPoolOverrideStore inner, int ttl, Clock clock) {
        return new CachedStrictPoolOverrideStore(inner, Caches.<StrictPoolOverride>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<StrictPoolOverride> findStrictPoolOverrides(StrictPoolOverrideStore store, StrictPoolOverrideQuery query) {
        return query.apply(store.list());
    }
}
