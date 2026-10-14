package com.acme.finance.closeops.reconciliation.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class LenientReconciliationBaselineStores {
    private LenientReconciliationBaselineStores() {}

    public static LenientReconciliationBaselineStore newMemoryLenientReconciliationBaselineStore() {
        return new MemoryLenientReconciliationBaselineStore(new HashMap<>(), new ArrayList<>());
    }

    public static LenientReconciliationBaselineStore newCachedLenientReconciliationBaselineStore(LenientReconciliationBaselineStore inner, int ttl, Clock clock) {
        return new CachedLenientReconciliationBaselineStore(
                inner,
                Caches.<LenientReconciliationBaseline>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<LenientReconciliationBaseline> findLenientReconciliationBaselines(LenientReconciliationBaselineStore store, LenientReconciliationBaselineQuery query) {
        return query.apply(store.list());
    }
}
