package com.acme.finance.cashmgmt.sweep.checkpoint;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class SweepQuotaStores {
    private SweepQuotaStores() {}

    public static SweepQuotaStore newMemorySweepQuotaStore() {
        return new MemorySweepQuotaStore(new HashMap<>(), new ArrayList<>());
    }

    public static SweepQuotaStore newCachedSweepQuotaStore(SweepQuotaStore inner, int ttl, Clock clock) {
        return new CachedSweepQuotaStore(inner, Caches.<SweepQuota>newTtlCache(64, ttl, clock), 0, 0);
    }

    public static List<SweepQuota> findSweepQuotas(SweepQuotaStore store, SweepQuotaQuery query) {
        return query.apply(store.list());
    }
}
