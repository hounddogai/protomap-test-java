package com.acme.finance.revrec.schedule.schedulebatch;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class CappedScheduleQuotaStores {
    private CappedScheduleQuotaStores() {}

    public static CappedScheduleQuotaStore newMemoryCappedScheduleQuotaStore() {
        return new MemoryCappedScheduleQuotaStore(new HashMap<>(), new ArrayList<>());
    }

    public static CappedScheduleQuotaStore newCachedCappedScheduleQuotaStore(CappedScheduleQuotaStore inner, int ttl, Clock clock) {
        return new CachedCappedScheduleQuotaStore(
                inner,
                Caches.<CappedScheduleQuota>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<CappedScheduleQuota> findCappedScheduleQuotas(CappedScheduleQuotaStore store, CappedScheduleQuotaQuery query) {
        return query.apply(store.list());
    }
}
