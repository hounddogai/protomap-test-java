package com.acme.finance.credit.exposure.entry;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class TieredExposureQuotaStores {
    private TieredExposureQuotaStores() {}

    public static TieredExposureQuotaStore newMemoryTieredExposureQuotaStore() {
        return new MemoryTieredExposureQuotaStore(new HashMap<>(), new ArrayList<>());
    }

    public static TieredExposureQuotaStore newCachedTieredExposureQuotaStore(TieredExposureQuotaStore inner, int ttl, Clock clock) {
        return new CachedTieredExposureQuotaStore(
                inner,
                Caches.<TieredExposureQuota>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<TieredExposureQuota> findTieredExposureQuotas(TieredExposureQuotaStore store, TieredExposureQuotaQuery query) {
        return query.apply(store.list());
    }
}
