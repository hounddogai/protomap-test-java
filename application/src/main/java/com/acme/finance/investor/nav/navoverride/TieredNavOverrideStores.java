package com.acme.finance.investor.nav.navoverride;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredNavOverrideStores {
    private TieredNavOverrideStores() {}

    public static TieredNavOverrideStore newMemoryTieredNavOverrideStore() {
        return new MemoryTieredNavOverrideStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredNavOverrideStore newCachedTieredNavOverrideStore(TieredNavOverrideStore inner, int ttl, Clock clock) {
        return new CachedTieredNavOverrideStore(inner, Caches.<TieredNavOverride>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<TieredNavOverride> findTieredNavOverrides(TieredNavOverrideStore store, TieredNavOverrideQuery query) {
        return query.apply(store.list());
    }
}
