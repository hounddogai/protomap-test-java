package com.acme.finance.leasing.remeasurement.quota;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class RemeasurementQuotaStores {
    private RemeasurementQuotaStores() {}

    public static RemeasurementQuotaStore newMemoryRemeasurementQuotaStore() {
        return new MemoryRemeasurementQuotaStore(new HashMap<>(), new ArrayList<>());
    }

    public static RemeasurementQuotaStore newCachedRemeasurementQuotaStore(RemeasurementQuotaStore inner, int ttl, Clock clock) {
        return new CachedRemeasurementQuotaStore(inner, Caches.<RemeasurementQuota>newTtlCache(512, ttl, clock), 0, 0);
    }

    public static List<RemeasurementQuota> findRemeasurementQuotas(RemeasurementQuotaStore store, RemeasurementQuotaQuery query) {
        return query.apply(store.list());
    }
}
