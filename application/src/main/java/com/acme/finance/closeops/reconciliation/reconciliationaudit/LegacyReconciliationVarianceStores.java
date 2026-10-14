package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LegacyReconciliationVarianceStores {
    private LegacyReconciliationVarianceStores() {}

    public static LegacyReconciliationVarianceStore newMemoryLegacyReconciliationVarianceStore() {
        return new MemoryLegacyReconciliationVarianceStore(new HashMap<>(), new ArrayList<>());
    }

    public static LegacyReconciliationVarianceStore newCachedLegacyReconciliationVarianceStore(LegacyReconciliationVarianceStore inner, int ttl, Clock clock) {
        return new CachedLegacyReconciliationVarianceStore(
                inner,
                Caches.<LegacyReconciliationVariance>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<LegacyReconciliationVariance> findLegacyReconciliationVariances(LegacyReconciliationVarianceStore store, LegacyReconciliationVarianceQuery query) {
        return query.apply(store.list());
    }
}
