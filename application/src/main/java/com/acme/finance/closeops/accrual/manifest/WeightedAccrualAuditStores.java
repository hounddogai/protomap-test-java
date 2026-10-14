package com.acme.finance.closeops.accrual.manifest;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class WeightedAccrualAuditStores {
    private WeightedAccrualAuditStores() {}

    public static WeightedAccrualAuditStore newMemoryWeightedAccrualAuditStore() {
        return new MemoryWeightedAccrualAuditStore(new HashMap<>(), new ArrayList<>());
    }

    public static WeightedAccrualAuditStore newCachedWeightedAccrualAuditStore(WeightedAccrualAuditStore inner, int ttl, Clock clock) {
        return new CachedWeightedAccrualAuditStore(
                inner,
                Caches.<WeightedAccrualAudit>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<WeightedAccrualAudit> findWeightedAccrualAudits(WeightedAccrualAuditStore store, WeightedAccrualAuditQuery query) {
        return query.apply(store.list());
    }
}
