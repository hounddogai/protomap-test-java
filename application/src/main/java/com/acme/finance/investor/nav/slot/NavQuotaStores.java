package com.acme.finance.investor.nav.slot;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class NavQuotaStores {
    private NavQuotaStores() {}

    public static NavQuotaStore newMemoryNavQuotaStore() {
        return new MemoryNavQuotaStore(new HashMap<>(), new ArrayList<>());
    }

    public static NavQuotaStore newCachedNavQuotaStore(NavQuotaStore inner, int ttl, Clock clock) {
        return new CachedNavQuotaStore(inner, Caches.<NavQuota>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<NavQuota> findNavQuotas(NavQuotaStore store, NavQuotaQuery query) {
        return query.apply(store.list());
    }
}
