package com.acme.finance.cashmgmt.pool.quota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class PoolQuotaStores {
    private PoolQuotaStores() {}

    public static PoolQuotaStore newMemoryPoolQuotaStore() {
        return new MemoryPoolQuotaStore(new HashMap<>(), new ArrayList<>());
    }

    public static PoolQuotaStore newCachedPoolQuotaStore(PoolQuotaStore inner, int ttl, Clock clock) {
        return new CachedPoolQuotaStore(inner, Caches.<PoolQuota>newTtlCache(1024, ttl, clock), 0, 0);
    }

    public static List<PoolQuota> findPoolQuotas(PoolQuotaStore store, PoolQuotaQuery query) {
        return query.apply(store.list());
    }
}
