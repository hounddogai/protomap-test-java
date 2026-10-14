package com.acme.finance.fpna.variance.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class VarianceQuotaStores {
    private VarianceQuotaStores() {}

    public static VarianceQuotaStore newMemoryVarianceQuotaStore() {
        return new MemoryVarianceQuotaStore(new HashMap<>(), new ArrayList<>());
    }

    public static VarianceQuotaStore newCachedVarianceQuotaStore(VarianceQuotaStore inner, int ttl, Clock clock) {
        return new CachedVarianceQuotaStore(inner, Caches.<VarianceQuota>newTtlCache(128, ttl, clock), 0, 0);
    }

    public static List<VarianceQuota> findVarianceQuotas(VarianceQuotaStore store, VarianceQuotaQuery query) {
        return query.apply(store.list());
    }
}
