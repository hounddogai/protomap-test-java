package com.acme.finance.investor.nav.draft;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduledNavQuotaStores {
    private ScheduledNavQuotaStores() {}

    public static ScheduledNavQuotaStore newMemoryScheduledNavQuotaStore() {
        return new MemoryScheduledNavQuotaStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduledNavQuotaStore newCachedScheduledNavQuotaStore(ScheduledNavQuotaStore inner, int ttl, Clock clock) {
        return new CachedScheduledNavQuotaStore(inner, Caches.<ScheduledNavQuota>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<ScheduledNavQuota> findScheduledNavQuotas(ScheduledNavQuotaStore store, ScheduledNavQuotaQuery query) {
        return query.apply(store.list());
    }
}
