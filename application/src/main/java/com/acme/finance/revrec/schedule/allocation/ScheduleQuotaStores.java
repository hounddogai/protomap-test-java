package com.acme.finance.revrec.schedule.allocation;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ScheduleQuotaStores {
    private ScheduleQuotaStores() {}

    public static ScheduleQuotaStore newMemoryScheduleQuotaStore() {
        return new MemoryScheduleQuotaStore(new HashMap<>(), new ArrayList<>());
    }

    public static ScheduleQuotaStore newCachedScheduleQuotaStore(ScheduleQuotaStore inner, int ttl, Clock clock) {
        return new CachedScheduleQuotaStore(inner, Caches.<ScheduleQuota>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<ScheduleQuota> findScheduleQuotas(ScheduleQuotaStore store, ScheduleQuotaQuery query) {
        return query.apply(store.list());
    }
}
