package com.acme.finance.closeops.reconciliation.audit;

import com.acme.finance.kit.cache.Caches;
import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class ReconciliationPreferenceStores {
    private ReconciliationPreferenceStores() {}

    public static ReconciliationPreferenceStore newMemoryReconciliationPreferenceStore() {
        return new MemoryReconciliationPreferenceStore(new HashMap<>(), new ArrayList<>());
    }

    public static ReconciliationPreferenceStore newCachedReconciliationPreferenceStore(ReconciliationPreferenceStore inner, int ttl, Clock clock) {
        return new CachedReconciliationPreferenceStore(
                inner,
                Caches.<ReconciliationPreference>newTtlCache(64, ttl, clock),
                0,
                0);
    }

    public static List<ReconciliationPreference> findReconciliationPreferences(ReconciliationPreferenceStore store, ReconciliationPreferenceQuery query) {
        return query.apply(store.list());
    }
}
