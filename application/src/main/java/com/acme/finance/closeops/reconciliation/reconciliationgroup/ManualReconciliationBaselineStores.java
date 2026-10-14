package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ManualReconciliationBaselineStores {
    private ManualReconciliationBaselineStores() {}

    public static ManualReconciliationBaselineStore newMemoryManualReconciliationBaselineStore() {
        return new MemoryManualReconciliationBaselineStore(new HashMap<>(), new ArrayList<>());
    }

    public static ManualReconciliationBaselineStore newCachedManualReconciliationBaselineStore(ManualReconciliationBaselineStore inner, int ttl, Clock clock) {
        return new CachedManualReconciliationBaselineStore(
                inner,
                Caches.<ManualReconciliationBaseline>newTtlCache(512, ttl, clock),
                0,
                0);
    }

    public static List<ManualReconciliationBaseline> findManualReconciliationBaselines(ManualReconciliationBaselineStore store, ManualReconciliationBaselineQuery query) {
        return query.apply(store.list());
    }
}
