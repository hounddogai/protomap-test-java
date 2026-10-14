package com.acme.finance.closeops.reconciliation.threshold;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReconciliationQuotaStores {
    private ReconciliationQuotaStores() {}

    public static ReconciliationQuotaStore newMemoryReconciliationQuotaStore() {
        return new MemoryReconciliationQuotaStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReconciliationQuotaStore newCachedReconciliationQuotaStore(ReconciliationQuotaStore inner, int ttl, Clock clock) {
        return new CachedReconciliationQuotaStore(
                inner,
                Caches.<ReconciliationQuota>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<ReconciliationQuota> findReconciliationQuotas(ReconciliationQuotaStore store, ReconciliationQuotaQuery query) {
        return query.apply(store.list());
    }
}
