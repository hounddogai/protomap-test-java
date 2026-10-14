package com.acme.finance.closeops.reconciliation.bundle;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReconciliationBundleStores {
    private ReconciliationBundleStores() {}

    public static ReconciliationBundleStore newMemoryReconciliationBundleStore() {
        return new MemoryReconciliationBundleStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReconciliationBundleStore newCachedReconciliationBundleStore(ReconciliationBundleStore inner, int ttl, Clock clock) {
        return new CachedReconciliationBundleStore(
                inner,
                Caches.<ReconciliationBundle>newTtlCache(256, ttl, clock),
                0,
                0);
    }

    public static List<ReconciliationBundle> findReconciliationBundles(ReconciliationBundleStore store, ReconciliationBundleQuery query) {
        return query.apply(store.list());
    }
}
