package com.acme.finance.investor.nav.preference;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedNavGroupStores {
    private CappedNavGroupStores() {}

    public static CappedNavGroupStore newMemoryCappedNavGroupStore() {
        return new MemoryCappedNavGroupStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedNavGroupStore newCachedCappedNavGroupStore(CappedNavGroupStore inner, int ttl, Clock clock) {
        return new CachedCappedNavGroupStore(inner, Caches.<CappedNavGroup>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<CappedNavGroup> findCappedNavGroups(CappedNavGroupStore store, CappedNavGroupQuery query) {
        return query.apply(store.list());
    }
}
